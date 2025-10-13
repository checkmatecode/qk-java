package com.qk.management.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.qk.common.PageResult;
import com.qk.dto.activity.ActivityDTO;
import com.qk.entity.Activity;
import com.qk.management.mapper.ActivityMapper;
import com.qk.management.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/9 15:21
 */
@Service
public class ActivityServiceImpl implements ActivityService {
    @Autowired
    private ActivityMapper activityMapper;

    @Override
    public List<Activity> listByType(Integer type) {
        return activityMapper.selectByType( type);
    }

    @Override
    public PageResult<Activity> pageType(Integer type, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<Activity> activities = activityMapper.selectByType(type);
        Page<Activity> pageInfo = (Page<Activity>) activities;
        return PageResult.<Activity>builder()
                .total((int)pageInfo.getTotal())
                .rows(pageInfo.getResult())
                .build();
    }

    @Override
    public void update(Activity activity) {
        activity.setUpdateTime(LocalDateTime.now());
        activityMapper.update(activity);
    }

    @Override
    public Activity getById(Integer id) {
        Activity activity = activityMapper.selectById(id);
        return activity;
    }

    @Override
    public void deleteById(Integer id) {
        activityMapper.deleteById(id);
    }

    @Override
    public void add(Activity activity) {
        boolean hasNull = BeanUtil.hasNullField(activity, "id",  "discount", "voucher", "createTime", "updateTime");
        if (hasNull) {
            throw new RuntimeException("参数错误");
        }
        activity.setCreateTime(LocalDateTime.now());
        activity.setUpdateTime(LocalDateTime.now());
        activityMapper.insert(activity);
    }

    @Override
    public PageResult<Activity> list(ActivityDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        List<Activity> result = activityMapper.selectByPage(dto);
        Page<Activity> page = (Page<Activity>)  result;
        return PageResult.<Activity>builder()
                .total(Long.valueOf(page.getTotal()).intValue())
                .rows(page.getResult())
                .build();
    }
}
