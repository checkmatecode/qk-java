package com.qk.management.controller;

import com.qk.common.Result;
import com.qk.common.constant.BusinessStatusConstants;
import com.qk.entity.Business;
import com.qk.management.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * @author 李智勇
 * @data 2025/10/15 11:25
 */

@RestController
@RequestMapping("/businesses")
public class BusinessController {
    @Autowired
    private BusinessService businessService;
@PostMapping
//添加商机
    public Result add(@RequestBody Business business){
    business.setStatus(BusinessStatusConstants.WAIT_ALLOCATION);
    business.setCreateTime(LocalDateTime.now());
    business.setUpdateTime(LocalDateTime.now());
    businessService.save(business);
    return Result.success();
}
}
