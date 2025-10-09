package com.qk.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author 李智勇
 * @data 2025/10/8 17:54
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    // 角色id
    private Integer id;
    // 角色名称
    private String name;
    // 角色标识
    private String label;
    // 备注
    private String remark;
    // 创建时间
    private LocalDateTime createTime;
    // 更新时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
