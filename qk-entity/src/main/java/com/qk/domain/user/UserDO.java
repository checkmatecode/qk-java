package com.qk.domain.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author 李智勇
 * @data 2025/10/8 17:58
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDO  {
    /**
     * 用户ID，主键
     */
    private Integer id;

    /**
     * 用户名，唯一
     */
    private String username;

    /**
     * 密码，默认值为'123456'
     */
    private String password;

    /**
     * 姓名
     */
    private String name;

    /**
     * 手机号，唯一
     */
    private String phone;

    /**
     * 邮箱，唯一
     */
    private String email;

    /**
     * 性别，1: 男，2: 女
     */
    private Integer gender;

    /**
     * 状态，1: 正常，0: 停用
     */
    private Integer status;

    /**
     * 部门ID，关联部门表主键
     */
    private Integer deptId;

    /**
     * 角色ID，关联角色表主键
     */
    private Integer roleId;

    /**
     * 头像URL
     */
    private String image;

    /**
     * 备注，50字以内
     */
    private String remark;
    // 部门名称
    private String deptName;
    // 角色名称
    private String roleName;
    private LocalDateTime createTime; //创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime; //修改时间
}
