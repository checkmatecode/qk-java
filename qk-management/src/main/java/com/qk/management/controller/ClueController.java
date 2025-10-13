package com.qk.management.controller;

import com.qk.common.Result;
import com.qk.dto.clue.ClueDTO;
import com.qk.management.service.ClueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * @author 李智勇
 * @data 2025/10/13 21:09
 */
@RestController
@RequestMapping("/clues")
public class ClueController {
    @Autowired
    private ClueService clueService;


    @PostMapping
    public Result addRule(@RequestBody ClueDTO dto){
        clueService.addClue(dto);
        return Result.success();
    }
}
