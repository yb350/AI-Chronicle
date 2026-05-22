package com.aichronicle.service.impl;

import com.aichronicle.dto.EvolveRequest;
import com.aichronicle.dto.GenesisRequest;
import com.aichronicle.entity.ChronicleEvent;
import com.aichronicle.entity.SoulNode;
import com.aichronicle.entity.WorldAxiom;
import com.aichronicle.mapper.ChronicleEventMapper;
import com.aichronicle.mapper.SoulNodeMapper;
import com.aichronicle.mapper.WorldAxiomMapper;
import com.aichronicle.service.WorldService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 世界核心服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WorldServiceImpl implements WorldService {

    private final WorldAxiomMapper worldAxiomMapper;
    private final SoulNodeMapper soulNodeMapper;
    private final ChronicleEventMapper chronicleEventMapper;

    // 声明虚拟线程池 (Java 21 特性)
    private final ExecutorService virtualThreadPool = Executors.newVirtualThreadPerTaskExecutor();

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long genesisWorld(GenesisRequest request) {
        log.info("开始创世纪: {}", request.getWorldName());
        
        // 1. 模拟调用 MiMo-Pro 生成 axiom_json
        String mockedAxiomJson = "{\"physics_laws\":\"能量守恒\",\"tech_tree\":\"修仙元婴期上限\",\"economic_system\":\"灵石本位\"}";

        // 2. 保存世界常数
        WorldAxiom axiom = new WorldAxiom();
        axiom.setWorldName(request.getWorldName());
        axiom.setBackgroundDesc(request.getDesc());
        axiom.setAxiomJson(mockedAxiomJson);
        axiom.setCurrentVirtualYear(1);
        axiom.setCreateTime(LocalDateTime.now());
        worldAxiomMapper.insert(axiom);

        log.info("创世纪完成, 世界ID: {}", axiom.getId());
        return axiom.getId();
    }

    @Override
    public void evolveWorld(EvolveRequest request) {
        log.info("触发年度演化推演, 世界ID: {}, 推演年数: {}", request.getWorldId(), request.getYearsToEvolve());
        
        // 获取世界常数
        WorldAxiom worldAxiom = worldAxiomMapper.selectById(request.getWorldId());
        if (worldAxiom == null) {
            throw new RuntimeException("世界不存在");
        }

        // 使用虚拟线程池异步执行年度推演
        virtualThreadPool.submit(() -> {
            try {
                for (int i = 0; i < request.getYearsToEvolve(); i++) {
                    int currentYear = worldAxiom.getCurrentVirtualYear() + 1;
                    worldAxiom.setCurrentVirtualYear(currentYear);
                    worldAxiomMapper.updateById(worldAxiom);
                    
                    log.info(">>> 开始第 {} 年的推演 <<<", currentYear);
                    
                    // 获取活跃节点
                    LambdaQueryWrapper<SoulNode> queryWrapper = new LambdaQueryWrapper<>();
                    queryWrapper.eq(SoulNode::getWorldId, request.getWorldId())
                            .ne(SoulNode::getStatus, "INACTIVE");
                    List<SoulNode> activeNodes = soulNodeMapper.selectList(queryWrapper);

                    // 此处模拟大模型生成事件与异步队列消息投递
                    // (省略与RocketMQ交互的复杂逻辑，直接保存事件)
                    ChronicleEvent event = new ChronicleEvent();
                    event.setWorldId(request.getWorldId());
                    event.setVirtualYear(currentYear);
                    event.setEventTitle("第" + currentYear + "年大事件：灵气复苏");
                    event.setEventContent("天地色变，万物生发。众多NPC获得突破。");
                    event.setReasoningPath("由于能量守恒逻辑，灵气积聚达到阈值，引发系统性爆发。");
                    chronicleEventMapper.insert(event);
                    
                    // 模拟NPC状态流转耗时
                    Thread.sleep(100); 
                }
                log.info("推演结束, 世界 {} 已演化至第 {} 年", worldAxiom.getWorldName(), worldAxiom.getCurrentVirtualYear());
            } catch (Exception e) {
                log.error("演化推演过程异常", e);
            }
        });
    }

    @Override
    public Map<String, Object> getSpatialGraph(Long worldId) {
        log.info("获取 3D 控制台拓扑数据, 世界ID: {}", worldId);
        
        LambdaQueryWrapper<SoulNode> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SoulNode::getWorldId, worldId);
        List<SoulNode> nodes = soulNodeMapper.selectList(queryWrapper);
        
        // 模拟边关系（因果链、敌对联盟）
        Map<String, Object> graphData = new HashMap<>();
        graphData.put("nodes", nodes);
        // 这里应有根据 chronicle_event 和 业务逻辑推导出的 links 列表
        graphData.put("links", List.of()); 
        
        return graphData;
    }
}
