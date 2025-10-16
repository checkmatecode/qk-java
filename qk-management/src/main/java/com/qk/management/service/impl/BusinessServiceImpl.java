package com.qk.management.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.qk.common.PageResult;
import com.qk.common.constant.BusinessStatusConstants;
import com.qk.common.enums.ParamEnum;
import com.qk.common.exception.CommonException;
import com.qk.domain.business.BusinessDO;

import com.qk.dto.business.BusinessDTO;
import com.qk.dto.business.BusinessListDTO;
import com.qk.entity.Business;
import com.qk.management.mapper.BusinessMapper;
import com.qk.management.service.BusinessService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @author 李智勇
 * @data 2025/10/15 11:27
 */

@Slf4j
@Service
public class BusinessServiceImpl extends ServiceImpl<BusinessMapper, Business> implements BusinessService {
@Autowired
private BusinessMapper businessMapper;
    @Override
    public PageResult<BusinessDO> businessList(BusinessListDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        List<BusinessDO> list = businessMapper.selectByPage(dto);
        Page<BusinessDO> page = (Page<BusinessDO>) list;

        return PageResult.<BusinessDO>builder()
                .total(page.getTotal())
                .rows(page.getResult())
                .build();
    }
    @Override
    public void businessadd(BusinessDTO dto) {
        if (ObjectUtil.isEmpty(dto.getName())||ObjectUtil.isEmpty(dto.getPhone())){
            CommonException.throwCommonException(ParamEnum.PARAM_ERROR);
        }
        Business business = BeanUtil.copyProperties(dto, Business.class);
        business.setStatus(BusinessStatusConstants.WAIT_ALLOCATION);
        business.setCreateTime(LocalDateTime.now());
        business.setUpdateTime(LocalDateTime.now());
        this.save(business);
    }


}
