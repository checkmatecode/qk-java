package com.qk.entity;

import com.qk.LDtime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 李智勇
 * @data 2025/10/8 17:54
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role extends LDtime {
    // 角色id
    private Integer id;
    // 角色名称
    private String name;
    // 角色标识
    private String label;
    // 备注
    private String remark;

}
