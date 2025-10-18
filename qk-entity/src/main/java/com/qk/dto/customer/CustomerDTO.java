package com.qk.dto.customer;

import com.qk.dto.PageDTO;
import lombok.*;

/**
 * @author 李智勇
 * @data 2025/10/18 20:11
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerDTO extends PageDTO{
    //手机号
    private String phone;
    //客户姓名
    private String name;
    //渠道来源
    private Integer channel;
    //意向学科
    private Integer subject;
}
