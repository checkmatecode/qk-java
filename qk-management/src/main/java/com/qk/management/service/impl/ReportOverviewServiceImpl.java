package com.qk.management.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.qk.domain.business.BusinessCountDO;
import com.qk.domain.clue.ClueCountDO;
import com.qk.management.mapper.BusinessMapper;
import com.qk.management.mapper.ClueMapper;
import com.qk.management.service.ReportOverviewService;
import com.qk.vo.portal.PortalVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
/**
 * @author 李智勇
 * @data 2025/10/15 20:14
 */

@Slf4j
@Service
@SuppressWarnings("all")
public class ReportOverviewServiceImpl implements ReportOverviewService {

    @Autowired
    private ClueMapper clueMapper;
    @Autowired
    private BusinessMapper businessMapper;

    @Override
    public PortalVO reportOverview() {
        // 统计线索相关数据
        ClueCountDO clueCountDO = clueMapper.selectCountClue();
        // 统计商机相关数据
        BusinessCountDO businessCountDO = businessMapper.selectCountBusiness();
        // 线索数据封装到VO
        PortalVO vo = BeanUtil.copyProperties(clueCountDO, PortalVO.class);
        // 商机数据封装到VO
        BeanUtil.copyProperties(businessCountDO, vo);
        return vo;
    }
}
