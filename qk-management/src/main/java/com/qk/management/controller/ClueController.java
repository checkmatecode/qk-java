package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.common.constant.ClueStatusConstants;
import com.qk.domain.clue.ClueDO;
import com.qk.domain.clue.CluePoolDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.dto.clue.ClueListPoolDTO;
import com.qk.dto.clue.UpdateClueInfoDTO;
import com.qk.entity.Clue;
import com.qk.management.service.ClueService;
import com.qk.vo.clue.ClueVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * @author 李智勇
 * @data 2025/10/13 21:09
 */
@Slf4j
@RestController
@RequestMapping("/clues")
public class ClueController {
    @Autowired
    private ClueService clueService;
    @GetMapping("/pool")
    public Result listPoolClue(ClueListPoolDTO dto) {
        PageResult<CluePoolDO>  result = clueService.listPoolClue(dto);
        return Result.success(result);
    }
    @PutMapping("/false/{id}")
    public Result updateClueStatusToFalse(@PathVariable Integer id) {
        clueService.updateById(Clue.builder()
                .id(id)
                .status(ClueStatusConstants.FAKE_CLUE)
                .updateTime(LocalDateTime.now())
                .build());
        return Result.success();
    }

    @PutMapping("/toBusiness/{id}")
    public Result toBusiness(@PathVariable Integer id) {
        clueService.toBusiness(id);
        return Result.success();
    }
    @PutMapping
    public Result updateClueInfoById(@RequestBody UpdateClueInfoDTO dto) {
        clueService.updateClueInfoById(dto);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getClueInfoById(@PathVariable Integer id){
        ClueVO vo= clueService.getClueInfoById(id);
        return Result.success(vo);
    }

    @PutMapping("/assign/{clueId}/{userId}")
    public Result updateClueById(@PathVariable Integer clueId, @PathVariable Integer userId) {
        clueService.updateById(Clue.builder()
                .id(clueId)
                .userId(userId)
                .updateTime(LocalDateTime.now())
                .status(ClueStatusConstants.WAIT_FOLLOW_UP)
                .build());
        return Result.success();
    }

    @GetMapping
    public Result list(ClueListDTO dto) {
        PageResult<ClueDO>  result = clueService.clueList(dto);
        return Result.success(result);
    }
    @PostMapping
    public Result addCule(@RequestBody ClueDTO dto){
        clueService.addClue(dto);
        return Result.success();
    }
}
