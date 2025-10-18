package com.qk.domain.customer;

import com.qk.entity.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * @author 李智勇
 * @data 2025/10/18 20:19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDO extends Customer {
    //意向课程
    private String courseName;

}
