package com.qk.dto.operatelog;

import com.qk.dto.PageDTO;
import lombok.*;

/**
 * @author 李智勇
 * @data 2025/10/20 8:05
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class OperateLogDTO extends PageDTO{
    //操作用户
    private String operateUserName;
}
