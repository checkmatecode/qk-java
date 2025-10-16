package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.common.constant.BusinessStatusConstants;
import com.qk.domain.business.BusinessDO;
import com.qk.dto.business.BusinessDTO;
import com.qk.dto.business.BusinessListDTO;
import com.qk.entity.Business;
import com.qk.management.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    @PutMapping("/assign/{businessId}/{userId}")
    public Result updateBusinessById(@PathVariable Integer businessId, @PathVariable Integer userId) {
        businessService.updateById(Business.builder()
                .id(businessId)
                .userId(userId)
                .updateTime(LocalDateTime.now())
                .status( BusinessStatusConstants.WAIT_FOLLOW_UP)
                .build());
        return Result.success();
    }

    @GetMapping
    public Result list(BusinessListDTO dto) {
        PageResult<BusinessDO> result = businessService.businessList(dto);
        return Result.success(result);
    }

    @PostMapping
    public Result add(@RequestBody BusinessDTO dto) {
        businessService.businessadd(dto);
        return Result.success();
    }
}
