package com.qk.dto.business;
import com.qk.dto.PageDTO;
import lombok.*;
/**
 * @author 李智勇
 * @data 2025/10/18 19:24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BusinessListPoolDTO extends PageDTO{
    //商机 id
    private Integer businessId;
    //客户姓名
    private String name;
    //手机号
    private String phone;
    //意向学科
    private String subject;
}
