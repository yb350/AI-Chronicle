package com.aichronicle.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 编年史-因果事件实体类
 * 映射 chronicle_event 表
 */
@Data
@TableName("chronicle_event")
public class ChronicleEvent {

    /**
     * 事件ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属世界ID
     */
    private Long worldId;

    /**
     * 发生年份
     */
    private Integer virtualYear;

    /**
     * 事件标题
     */
    private String eventTitle;

    /**
     * 事件详细叙述
     */
    private String eventContent;

    /**
     * 大模型生成该事件时的思维链(CoT)
     */
    private String reasoningPath;

    /**
     * 前序因果事件ID
     */
    private Long parentEventId;
}
