package com.aichronicle.mapper;

import com.aichronicle.entity.ChronicleEvent;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 编年史-因果事件 Mapper 接口
 */
@Mapper
public interface ChronicleEventMapper extends BaseMapper<ChronicleEvent> {
}
