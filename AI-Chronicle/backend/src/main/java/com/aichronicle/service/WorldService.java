package com.aichronicle.service;

import com.aichronicle.dto.EvolveRequest;
import com.aichronicle.dto.GenesisRequest;

import java.util.Map;

/**
 * 世界核心服务接口
 */
public interface WorldService {

    /**
     * 创世纪初始化
     * @param request 包含世界名称和背景描述
     * @return 创建的世界常数ID
     */
    Long genesisWorld(GenesisRequest request);

    /**
     * 触发年度演化推演
     * @param request 包含世界ID和推演年数
     */
    void evolveWorld(EvolveRequest request);

    /**
     * 获取 3D 控制台拓扑数据
     * @param worldId 世界ID
     * @return 包含节点和边关系的图数据
     */
    Map<String, Object> getSpatialGraph(Long worldId);
}
