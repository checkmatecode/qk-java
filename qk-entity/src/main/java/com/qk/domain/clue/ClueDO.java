package com.qk.domain.clue;

import com.qk.entity.Clue;
import lombok.*;
/**
 * @author 李智勇
 * @data 2025/10/14 11:00
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClueDO extends Clue {

    // 归属人姓名
    private String assignName;
}
