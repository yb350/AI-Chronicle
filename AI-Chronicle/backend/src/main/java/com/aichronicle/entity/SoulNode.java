package com.aichronicle.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 命格谱-智能体实体类
 * 映射 soul_node 表
 */
@Data
@TableName("soul_node")
public class SoulNode {

    /**
     * NPC ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属世界ID
     */
    private Long worldId;

    /**
     * NPC名字
     */
    private String name;

    /**
     * 性格指纹 (MBTI)
     */
    private String mbti;

    /**
     * 各项欲望权重（JSON如：{"ambition":0.9,"moral":0.2}）
     */
    private String personaWeights;

    /**
     * 当前状态 (INACTIVE, THINKING, COMMUNICATING, UPDATING)
     */
    private String status;

    /**
     * 压缩后的长期记忆（用于喂给长上下文）
     */
    private String summaryMemory;
}
