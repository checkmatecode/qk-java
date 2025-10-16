package com.qk.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qk.domain.business.BusinessCountDO;
import com.qk.domain.business.BusinessDO;
import com.qk.dto.business.BusinessListDTO;
import com.qk.entity.Business;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/15 11:26
 */
@Mapper
public interface BusinessMapper extends BaseMapper<Business> {
    List<BusinessDO> selectByPage(BusinessListDTO dto);

    BusinessCountDO selectCountBusiness();
}