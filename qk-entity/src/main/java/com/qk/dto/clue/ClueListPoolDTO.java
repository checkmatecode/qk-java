package com.qk.dto.clue;

import com.qk.dto.PageDTO;
import lombok.*;

/**
 * @author 李智勇
 * @data 2025/10/16 16:39
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ClueListPoolDTO extends PageDTO {
    // 线索id
    private Integer clueId;
    // 手机号
    private String  phone;
    //渠道来源
    private Integer channel;
}
