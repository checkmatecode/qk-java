package com.qk.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.pagehelper.Page;
import com.qk.domain.operatelog.OperateLogDO;
import com.qk.dto.operatelog.OperateLogDTO;
import com.qk.entity.OperateLog;
import org.apache.ibatis.annotations.Mapper;
/**
 * @author 李智勇
 * @data 2025/10/17 19:43
 */
@Mapper
public interface OperateLogMapper extends BaseMapper<OperateLog> {
    Page<OperateLogDO> selectByPage(OperateLogDTO dto);
}
