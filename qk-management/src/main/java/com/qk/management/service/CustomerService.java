package com.qk.management.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.domain.customer.CustomerDO;
import com.qk.dto.customer.CustomerAddDTO;
import com.qk.dto.customer.CustomerDTO;
import com.qk.entity.Customer;

/**
 * @author 李智勇
 * @data 2025/10/17 21:20
 */
public interface CustomerService extends IService<Customer> {
    void add(CustomerAddDTO dto);

    PageResult<CustomerDO> customerList(CustomerDTO dto);
}
