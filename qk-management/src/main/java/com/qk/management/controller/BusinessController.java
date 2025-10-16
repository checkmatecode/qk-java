package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.domain.business.BusinessDO;
import com.qk.dto.business.BusinessDTO;
import com.qk.dto.business.BusinessListDTO;
import com.qk.management.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * @author 李智勇
 * @data 2025/10/15 11:25
 */

@RestController
@RequestMapping("/businesses")
public class BusinessController {
    @Autowired
    private BusinessService businessService;
    @GetMapping
    public Result list(BusinessListDTO dto){
        PageResult<BusinessDO> result = businessService.businessList(dto);
        return Result.success(result);
    }
    @PostMapping
    public Result add(@RequestBody BusinessDTO dto){
    businessService.businessadd(dto);
    return Result.success();
}
}
