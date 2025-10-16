package com.qk.dto.business;

import com.qk.dto.PageDTO;
import lombok.*;

/**
 * @author 李智勇
 * @data 2025/10/16 10:03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BusinessListDTO extends PageDTO {
    //id
    private Integer id;
    // 客户姓名
    private String name;
    // 客户手机号
    private String phone;
    //状态
    private Integer status;
    //归属人
    private String assignName;


}
