package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.domain.clue.ClueDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.management.service.ClueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 李智勇
 * @data 2025/10/13 21:09
 */
@RestController
@RequestMapping("/clues")
public class ClueController {
    @Autowired
    private ClueService clueService;

    @GetMapping
    public Result list(ClueListDTO dto) {
        PageResult<ClueDO>  result = clueService.clueList(dto);
        return Result.success(result);
    }
    @PostMapping
    public Result addRule(@RequestBody ClueDTO dto){
        clueService.addClue(dto);
        return Result.success();
    }
}
