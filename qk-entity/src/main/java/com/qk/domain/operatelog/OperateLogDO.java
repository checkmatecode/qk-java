package com.qk.domain.operatelog;

import com.qk.entity.OperateLog;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 李智勇
 * @data 2025/10/20 8:08
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OperateLogDO extends OperateLog {
    //操作人
    private String operateUserName;
}
