package com.qk.management.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qk.domain.clue.ClueCountDO;
import com.qk.domain.clue.ClueDO;
import com.qk.domain.clue.CluePoolDO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.dto.clue.ClueListPoolDTO;
import com.qk.entity.Clue;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/13 20:52
 */
@Mapper
public interface ClueMapper extends BaseMapper<Clue>{
    List<CluePoolDO> selectFakeClueByPage(ClueListPoolDTO dto);

    ClueCountDO selectCountClue();

    List<ClueDO> selectByPage(ClueListDTO dto);

}
