package com.example.chatmind.mapper;

import com.example.chatmind.model.entity.Document;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Document 实体的 MyBatis 映射器接口，提供对 document 表的增删改查操作。
 *
 * <p>该接口使用 {@code @Mapper} 注解标记为 MyBatis 的数据访问层组件，
 * MyBatis 会基于 XML 映射文件或注解中的 SQL 自动生成实现类。
 * 所有方法对应 document  表的基本 CRUD 操作。</p>
 */
@Mapper
public interface DocumentMapper {
    int insert(Document document);

    Document selectById(String id);

    List<Document> selectAll();

    List<Document> selectByKbId(String kbId);

    int deleteById(String id);

    int updateById(Document document);
}
