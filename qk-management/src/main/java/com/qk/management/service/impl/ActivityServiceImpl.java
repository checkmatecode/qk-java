package com.qk.management.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.qk.common.PageResult;
import com.qk.common.enums.ParamEnum;
import com.qk.common.exception.CommonException;
import com.qk.dto.activity.ActivityDTO;
import com.qk.entity.Activity;
import com.qk.entity.Clue;
import com.qk.management.mapper.ActivityMapper;
import com.qk.management.mapper.ClueMapper;
import com.qk.management.service.ActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/9 15:21
 */
@Slf4j
@Service
public class ActivityServiceImpl implements ActivityService {
    @Autowired
    private ActivityMapper activityMapper;
    @Autowired
    private ClueMapper clueMapper;

    @Override
    public List<Activity> listByType(Integer type) {
        return activityMapper.selectByType( type);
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
        log.info("删除活动：{}", id);
        List<Clue> clues = clueMapper.selectList(Wrappers.lambdaQuery(Clue.class).eq(Clue::getActivityId, id));
        if (!clues.isEmpty()) {
            log.error("当前活动{}被线索 引用，无法删除", id);
            CommonException.throwCommonException(ParamEnum.ACTIVITY_REFERENCE_ERROR);
        }
        activityMapper.deleteById(id);
    }

    @Override
    public void add(Activity activity) {
        log.info("添加活动：{}", activity);
        boolean hasNull = BeanUtil.hasNullField(activity, "id",  "discount", "voucher", "createTime", "updateTime");
        if (hasNull) {
            log.error("参数有误");
            CommonException.throwCommonException(ParamEnum.PARAM_ERROR);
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
                .total(page.getTotal())
                .rows(page.getResult())
                .build();
    }
}
