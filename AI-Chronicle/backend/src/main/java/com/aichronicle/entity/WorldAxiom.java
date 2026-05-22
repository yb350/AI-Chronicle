package com.aichronicle.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 世界常数实体类
 * 映射 world_axiom 表
 */
@Data
@TableName("world_axiom")
public class WorldAxiom {

    /**
     * 世界ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 世界名称
     */
    private String worldName;

    /**
     * 初始文字描述
     */
    private String backgroundDesc;

    /**
     * 包含物理规律、技术树、经济体系的JSON
     */
    private String axiomJson;

    /**
     * 当前虚拟演化年份
     */
    private Integer currentVirtualYear;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
