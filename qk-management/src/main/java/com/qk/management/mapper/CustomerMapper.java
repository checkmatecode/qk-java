package com.qk.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qk.domain.customer.CustomerDO;
import com.qk.dto.customer.CustomerDTO;
import com.qk.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/17 21:21
 */
@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {
    List<CustomerDO> selectByPage(CustomerDTO dto);
}
