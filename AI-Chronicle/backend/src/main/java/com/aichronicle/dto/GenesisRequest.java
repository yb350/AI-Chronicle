package com.aichronicle.dto;

import lombok.Data;

/**
 * 创世纪请求 DTO
 */
@Data
public class GenesisRequest {
    /**
     * 世界名称
     */
    private String worldName;
    
    /**
     * 初始文字描述
     */
    private String desc;
}
