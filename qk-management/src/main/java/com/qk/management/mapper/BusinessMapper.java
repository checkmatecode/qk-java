package com.qk.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qk.domain.business.BusinessCountDO;
import com.qk.entity.Business;
import org.apache.ibatis.annotations.Mapper;
/**
 * @author 李智勇
 * @data 2025/10/15 11:26
 */
@Mapper
public interface BusinessMapper extends BaseMapper<Business> {
    BusinessCountDO selectCountBusiness();
}