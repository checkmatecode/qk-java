package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.dto.activity.ActivityDTO;
import com.qk.entity.Activity;
import com.qk.management.aop.anno.LogAnno;
import com.qk.management.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 李智勇
 * @data 2025/10/9 15:18
 */

@RestController
@RequestMapping("/activities")
public class ActivityController {
    @Autowired
    private ActivityService activityService;
    @GetMapping("/type/{type}")
    public Result listType(@PathVariable Integer type) {
        return Result.success(activityService.listByType(type));
    }
    @LogAnno
    @PutMapping
    public Result update(@RequestBody Activity activity){
        activityService.update(activity);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable("id") Integer id) {
        Activity activity = activityService.getById(id);
        return Result.success(activity);
    }
    @LogAnno
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        activityService.deleteById(id);
        return Result.success();
    }
    @LogAnno
    @PostMapping
    public Result add(@RequestBody Activity activity){
        activityService.add(activity);
        return Result.success();
    }
    @GetMapping
    public Result list(ActivityDTO dto){
        PageResult<Activity> pageResult = activityService.list(dto);
        return Result.success(pageResult);
    }

}
