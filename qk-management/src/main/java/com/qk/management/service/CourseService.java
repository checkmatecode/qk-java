package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.entity.Course;

/**
 * @author 李智勇
 * @data 2025/10/5 14:47
 */
public interface CourseService {
    PageResult<Course> pageSubject(Integer subject,Integer page, Integer pageSize);

    void deleteById(Integer id);

    void update(Course course);

    Course getById(Integer id);

    PageResult<Course> page(Integer subject, String name, Integer target, Integer page, Integer pageSize);

    void addCourse(Course course);
}