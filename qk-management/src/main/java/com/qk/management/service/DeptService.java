package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.entity.Dept;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/9/29 10:54
 */
public interface DeptService {
    List<Dept> list();

    void deleteById(Integer id);

    void update(Dept dept);

    Dept getById(Integer id);

    PageResult<Dept> page(String name, Integer status, Integer page, Integer pageSize);

    void addDept(Dept dept);
}
