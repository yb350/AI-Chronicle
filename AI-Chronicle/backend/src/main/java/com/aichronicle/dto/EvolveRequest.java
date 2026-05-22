package com.aichronicle.dto;

import lombok.Data;

/**
 * 年度演化推演请求 DTO
 */
@Data
public class EvolveRequest {
    /**
     * 世界 ID
     */
    private Long worldId;
    
    /**
     * 连续推演的年份数
     */
    private Integer yearsToEvolve;
}
