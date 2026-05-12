package com.example.chatmind.mapper;

import com.example.chatmind.model.entity.Agent;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Agent 实体的 MyBatis 映射器接口，提供对 agent 表的增删改查操作。
 *
 * <p>该接口使用 {@code @Mapper} 注解标记为 MyBatis 的数据访问层组件，
 * MyBatis 会基于 XML 映射文件或注解中的 SQL 自动生成实现类。
 * 所有方法对应 agent 表的基本 CRUD 操作。</p>
 */
@Mapper
public interface AgentMapper {
    int insert(Agent agent);

    Agent selectById(String id);

    List<Agent> selectAll();

    int deleteById(String id);

    int updateById(Agent agent);
}
