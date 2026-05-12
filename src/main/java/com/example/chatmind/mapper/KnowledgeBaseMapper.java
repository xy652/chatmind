package com.example.chatmind.mapper;

import com.example.chatmind.model.entity.KnowledgeBase;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * KnowledgeBase 实体的 MyBatis 映射器接口，提供对知识库表的增删改查及批量查询操作。
 *
 * <p>该接口通过 {@code @Mapper} 注解声明为 MyBatis 的映射器，
 * MyBatis 会在运行时通过动态代理生成实现类，具体 SQL 定义
 * 通常位于同名的 XML 映射文件中（如 KnowledgeBaseMapper.xml）。</p>
 *
 * <p>方法涵盖了单条记录的插入、查询、更新、删除，以及全量查询和按 ID 列表批量查询，
 * 可满足知识库管理的基本数据访问需求。</p>
 */
@Mapper
public interface KnowledgeBaseMapper {
    int insert(KnowledgeBase knowledgeBase);

    KnowledgeBase selectById(String id);

    List<KnowledgeBase> selectAll();

    /**
     * 根据 ID 列表批量查询知识库记录。
     *
     * <p>该方法用于一次性获取多个指定 ID 的知识库，避免循环单次查询带来的性能开销。
     * XML 映射中常使用 {@code <foreach>} 标签构建 {@code IN} 子句来实现。</p>
     *
     * @param ids 需要查询的知识库 ID 集合
     * @return 与传入 ID 对应的知识库列表，顺序不一定与输入一致（取决于 SQL 排序），
     *         若某些 ID 不存在则结果中不包含对应记录
     */
    List<KnowledgeBase> selectByIdBatch(List<String> ids);

    int deleteById(String id);

    int updateById(KnowledgeBase knowledgeBase);
}
