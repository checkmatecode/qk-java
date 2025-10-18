package com.qk.management.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.domain.business.BusinessDO;

import com.qk.domain.business.BusinessPoolDO;
import com.qk.dto.business.BusinessDTO;
import com.qk.dto.business.BusinessListDTO;
import com.qk.dto.business.BusinessListPoolDTO;
import com.qk.dto.business.UpdateBusinessInfoDTO;
import com.qk.entity.Business;
import com.qk.vo.business.BusinessVO;

/**
 * @author 李智勇
 * @data 2025/10/15 11:26
 */
public interface BusinessService extends IService<Business> {
    PageResult<BusinessPoolDO> listPoolBusiness(BusinessListPoolDTO dto);

    void toCustomer(Integer id);

    void updateBusinessInfoById(UpdateBusinessInfoDTO dto);

    BusinessVO getBusinessInfoById(Integer id);

    void businessadd(BusinessDTO dto);

    PageResult<BusinessDO> businessList(BusinessListDTO dto);
}