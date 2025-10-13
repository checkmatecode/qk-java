package com.qk.management.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.dto.clue.ClueDTO;
import com.qk.entity.Clue;

/**
 * @author 李智勇
 * @data 2025/10/13 20:53
 */
public interface ClueService extends IService<Clue> {
    void addClue(ClueDTO dto);
}
