package com.qk.dto.user;

import com.qk.dto.PageDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 李智勇
 * @data 2025/10/8 11:30
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO extends PageDTO {
    private String name; // 姓名
    private Integer status; // 状态
    private String phone; // 手机
    private Integer deptId; // 部门
}
