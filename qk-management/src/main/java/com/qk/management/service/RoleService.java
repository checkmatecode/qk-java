package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.entity.Role;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/4 16:33
 */
public interface RoleService {
    List<Role> list();

    void deleteById(Integer id);

    void update(Role role);

    Role getById(Integer id);

    PageResult<Role> page(String name, Integer page, Integer pageSize);

    void addRole(Role role);
}