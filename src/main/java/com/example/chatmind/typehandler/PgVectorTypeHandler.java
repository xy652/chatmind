package com.example.chatmind.typehandler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;
import org.apache.ibatis.type.MappedTypes;

import java.sql.*;

/**
 * 自定义 MyBatis 类型处理器，用于在 Java 的 float[] 与 PostgreSQL 的 vector 类型之间进行转换。
 *
 * <p>PostgreSQL 的 vector 类型（如 pgvector 扩展提供的类型）在数据库中通常以类似 {@code [1.0,2.0,3.0]}
 * 的字符串形式存储，而该处理器将 Java 的浮点数组与这种字符串格式互相映射。</p>
 *
 * <p>通过 {@code @MappedJdbcTypes} 和 {@code @MappedTypes} 注解，MyBatis 能够自动将该处理器
 * 应用到所有 JDBC 类型为 {@link JdbcType#OTHER} 且 Java 类型为 {@code float[]} 的字段映射中。
 * 当然，也可以在映射文件中通过 {@code typeHandler} 属性显式指定。</p>
 *
 * @see BaseTypeHandler
 */
// 指定该处理器处理的 JDBC 类型为 OTHER（通常用于非标准类型，如 PostgreSQL 的 vector）
@MappedJdbcTypes(JdbcType.OTHER)
// 指定该处理器处理的 Java 类型为 float 数组
@MappedTypes(float[].class)
public class PgVectorTypeHandler extends BaseTypeHandler<float[]>{

    /**
     * 设置 PreparedStatement 中非空参数的值。
     *
     * <p>将 Java 的 {@code float[]} 转换为 PostgreSQL vector 类型的字符串形式 {@code [a,b,c,...]}，
     * 然后通过 {@link PreparedStatement#setObject(int, Object, int)} 以 {@link Types#OTHER} 类型进行设置，
     * 以适配 pgvector 等扩展对 vector 类型的处理。</p>
     *
     * @param ps        PreparedStatement 对象
     * @param i         参数索引（从 1 开始）
     * @param parameter 要设置的浮点数组，不会为 null（因为 BaseTypeHandler 负责 null 值的处理）
     * @param jdbcType  来自映射配置的 JDBC 类型，此处理器中未直接使用
     * @throws SQLException 如果设置参数时发生数据库访问错误
     */
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, float[] parameter, JdbcType jdbcType) throws SQLException {
        // 构建 vector 的字符串表示: [元素1,元素2,...,元素N]
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int j = 0; j < parameter.length; j++) {
            sb.append(parameter[j]);
            // 如果不是最后一个元素，则添加逗号分隔符
            if (j < parameter.length - 1) sb.append(',');
        }
        sb.append(']');
        // 将字符串以 OTHER 类型设置到 SQL 参数中，让 PostgreSQL 的 vector 类型自动解析
        ps.setObject(i, sb.toString(), Types.OTHER);
    }

    /**
     * 根据列名从 ResultSet 中获取可为 null 的结果，并将其转换为 float[]。
     *
     * <p>先从 ResultSet 中读取 varchar 形式的 vector 字符串（如 {@code "[1.0,2.0,3.0]"}），
     * 然后调用 {@link #parse(String)} 方法解析为浮点数组。</p>
     *
     * @param rs         ResultSet 对象
     * @param columnName 列名
     * @return 解析后的浮点数组，如果数据库值为 null 则返回 null
     * @throws SQLException 如果获取数据时发生错误
     */
    @Override
    public float[] getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return parse(rs.getString(columnName));
    }

    /**
     * 根据列索引从 ResultSet 中获取可为 null 的结果，并将其转换为 float[]。
     *
     * @param rs          ResultSet 对象
     * @param columnIndex 列索引（从 1 开始）
     * @return 解析后的浮点数组，如果数据库值为 null 则返回 null
     * @throws SQLException 如果获取数据时发生错误
     */
    @Override
    public float[] getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return parse(rs.getString(columnIndex));
    }

    /**
     * 从存储过程调用的 CallableStatement 中获取可为 null 的结果，并将其转换为 float[]。
     *
     * @param cs          CallableStatement 对象
     * @param columnIndex 列索引（从 1 开始）
     * @return 解析后的浮点数组，如果数据库值为 null 则返回 null
     * @throws SQLException 如果获取数据时发生错误
     */
    @Override
    public float[] getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return parse(cs.getString(columnIndex));
    }

    /**
     * 将 vector 类型的字符串表示解析为 float 数组。
     *
     * <p>输入的字符串格式应为 {@code [1.0,2.0,3.0]}，方括号内包含逗号分隔的浮点数。
     * 该方法会移除首尾的方括号，然后按逗号拆分元素，逐一转换为 {@code float} 类型。</p>
     *
     * <p>特殊处理：</p>
     * <ul>
     *   <li>如果输入字符串为 {@code null}，直接返回 {@code null}。</li>
     *   <li>移除方括号后如果内容为空（例如输入为 {@code "[]"}），返回长度为 0 的数组。</li>
     * </ul>
     *
     * @param vectorText vector 的字符串表示，如 {@code "[1.0,2.0,3.0]"}
     * @return 对应的浮点数组，如果输入为 null 则返回 null
     */
    private float[] parse(String vectorText) {
        // 如果数据库字段为 null，直接返回 null
        if (vectorText == null) return null;
        // 去掉首尾的 "[" 和 "]"
        vectorText = vectorText.replace("[", "").replace("]", "");
        // 空数组的情况（"[]" 清理后为空字符串）
        if (vectorText.isBlank()) return new float[0];
        // 按逗号拆分每个元素
        String[] parts = vectorText.split(",");
        float[] arr = new float[parts.length];
        for (int i = 0; i < parts.length; i++) {
            // 先 trim 掉可能存在的空格，再解析为 float
            arr[i] = Float.parseFloat(parts[i].trim());
        }
        return arr;
    }
}
