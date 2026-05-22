package com.aichronicle.controller;

import com.aichronicle.dto.EvolveRequest;
import com.aichronicle.dto.GenesisRequest;
import com.aichronicle.service.WorldService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 核心 API 接口 Controller
 */
@RestController
@RequestMapping("/api/v1/world")
@RequiredArgsConstructor
public class WorldController {

    private final WorldService worldService;

    /**
     * 创世纪初始化接口
     */
    @PostMapping("/genesis")
    public Long genesisWorld(@RequestBody GenesisRequest request) {
        return worldService.genesisWorld(request);
    }

    /**
     * 触发年度演化推演接口
     */
    @PostMapping("/evolve")
    public String evolveWorld(@RequestBody EvolveRequest request) {
        worldService.evolveWorld(request);
        return "演化任务已提交至虚拟线程池";
    }

    /**
     * 获取 3D 控制台拓扑数据接口
     */
    @GetMapping("/spatial-graph")
    public Map<String, Object> getSpatialGraph(@RequestParam("worldId") Long worldId) {
        return worldService.getSpatialGraph(worldId);
    }
}
