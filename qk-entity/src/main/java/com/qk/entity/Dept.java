package com.qk.entity;

import com.qk.LDtime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 部门实体类
 * 对应数据库表 dept
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Dept extends LDtime {

    /**
     * 部门id，主键
     */
    private Integer id;

    /**
     * 部门名称
     */
    private String name;

    /**
     * 状态：0-停用，1-正常
     */
    private Integer status;


}