package com.example.chatmind.mapper;

import com.example.chatmind.model.entity.ChatSession;
import com.example.chatmind.model.entity.ChunkBgeM3;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * ChunkBgeM3 实体的 MyBatis 映射器接口，提供对 chunk_bge_m3 向量表的增删改查及相似性搜索操作。
 *
 * <p>该接口通过 {@code @Mapper} 注解注册为 MyBatis 的数据访问层组件，
 * MyBatis 将基于对应的 XML 映射文件或注解中的 SQL 生成实现代理类。</p>
 *
 * <p>除基础 CRUD 外，还封装了利用向量字段进行相似性检索的方法，
 * 以便在知识库（Knowledge Base）内按语义查找最相关的文本分块。</p>
 */
@Mapper
public interface ChunkBgeM3Mapper {
    int insert(ChunkBgeM3 chunkBgeM3);

    ChunkBgeM3 selectById(String id);

    int deleteById(String id);

    int updateById(ChunkBgeM3 chunkBgeM3);

    /**
     * 在指定知识库内执行向量相似性搜索，返回与给定向量最接近的前 N 个 Chunk 记录。
     *
     * <p>该方法通常用于语义检索场景：将用户查询转换为向量后，
     * 在特定知识库（kbId）的所有 chunk 中查找语义最相似的 Top-K 结果。
     * similaritySearch 的实现依赖数据库的向量索引（如 pgvector）进行高效检索。</p>
     *
     * @param kbId          知识库 ID，限定搜索范围以免跨知识库干扰
     * @param vectorLiteral 查询向量的字符串表示（例如 PostgreSQL vector 类型的字面量格式 {@code '[0.1, 0.2, ...]'}）
     * @param limit         返回的最大记录条数（Top-K）
     * @return 按相似度降序排列的 ChunkBgeM3 列表（实际排序由 SQL 中的 ORDER BY 子句控制）
     */
    List<ChunkBgeM3> similaritySearch(
            @Param("kbId") String kbId,
            @Param("vectorLiteral") String vectorLiteral,
            @Param("limit") int limit
    );
}
