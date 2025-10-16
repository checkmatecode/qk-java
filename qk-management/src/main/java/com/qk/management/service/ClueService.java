package com.qk.management.service;

import com.qk.common.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.domain.clue.ClueDO;
import com.qk.domain.clue.CluePoolDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.dto.clue.ClueListPoolDTO;
import com.qk.dto.clue.UpdateClueInfoDTO;
import com.qk.entity.Clue;
import com.qk.vo.clue.ClueVO;

/**
 * @author 李智勇
 * @data 2025/10/13 20:53
 */
public interface ClueService extends IService<Clue> {
    PageResult<CluePoolDO> listPoolClue(ClueListPoolDTO dto);

    void toBusiness(Integer id);

    void updateClueInfoById(UpdateClueInfoDTO dto);

    ClueVO getClueInfoById(Integer id);

    PageResult<ClueDO> clueList(ClueListDTO dto);

    void addClue(ClueDTO dto);


}
