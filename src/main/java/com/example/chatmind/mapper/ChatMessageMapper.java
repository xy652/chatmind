package com.example.chatmind.mapper;

import com.example.chatmind.model.entity.ChatMessage;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * ChatMessage 实体的 MyBatis 映射器接口，提供对 chat_message 表的增删改查操作。
 *
 * <p>该接口使用 {@code @Mapper} 注解标记为 MyBatis 的数据访问层组件，
 * MyBatis 会基于 XML 映射文件或注解中的 SQL 自动生成实现类。
 * 所有方法对应 chat_message 表的基本 CRUD 操作。</p>
 */
@Mapper
public interface ChatMessageMapper {
    int insert(ChatMessage chatMessage);

    ChatMessage selectById(String id);

    List<ChatMessage> selectBySessionId(String sessionId);

    List<ChatMessage> selectBySessionIdRecently(String sessionId, int limit);

    int deleteById(String id);

    int updateById(String id);
}
