package com.qk.management.service.impl;

import com.qk.entity.Dept;
import com.qk.management.mapper.DeptMappper;
import com.qk.management.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author 李智勇
 * @data 2025/9/29 10:55
 */

@Service

public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMappper deptMappper;
    @Override
    public void addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMappper.insert(dept);
    }
}
