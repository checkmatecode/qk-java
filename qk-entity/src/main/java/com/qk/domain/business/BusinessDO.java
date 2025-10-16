package com.qk.domain.business;

import com.qk.entity.Business;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 李智勇
 * @data 2025/10/16 9:57
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusinessDO extends Business {
    // 归属人姓名
    private String assignName;
}
