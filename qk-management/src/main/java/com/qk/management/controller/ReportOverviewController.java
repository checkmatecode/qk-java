package com.qk.management.controller;

import com.qk.common.Result;
import com.qk.management.service.ReportOverviewService;
import com.qk.vo.portal.PortalVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * @author 李智勇
 * @data 2025/10/15 20:05
 */

@RestController
@RequestMapping
@SuppressWarnings("all")
public class ReportOverviewController {

    @Autowired
    private ReportOverviewService reportOverviewService;

    @GetMapping("/report/overview")
    public Result reportOverview(){
        PortalVO vo = reportOverviewService.reportOverviewWitchCache();
        return Result.success(vo);
    }
}