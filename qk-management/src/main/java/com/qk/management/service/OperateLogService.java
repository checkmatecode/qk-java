package com.qk.management.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.domain.operatelog.OperateLogDO;
import com.qk.dto.operatelog.OperateLogDTO;
import com.qk.entity.OperateLog;
/**
 * @author 李智勇
 * @data 2025/10/17 19:44
 */
public interface OperateLogService extends IService<OperateLog> {

    PageResult<OperateLogDO> operateLogList(OperateLogDTO dto);
}
