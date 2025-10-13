package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.dto.activity.ActivityDTO;
import com.qk.entity.Activity;
import com.qk.entity.User;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/9 15:21
 */
public interface ActivityService {
    List<Activity> listByType(Integer type);

    PageResult<Activity> pageType(Integer type, Integer page, Integer pageSize);

    void update(Activity activity);

    Activity getById(Integer id);

    void deleteById(Integer id);

    void add(Activity activity);

    PageResult<Activity> list(ActivityDTO dto);

}
