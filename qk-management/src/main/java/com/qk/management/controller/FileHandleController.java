package com.qk.management.controller;

import com.qk.common.Result;
import com.qk.common.util.AliYunOSSOperators;
import com.qk.management.aop.anno.LogAnno;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;
import java.util.UUID;

/**
 * @author 李智勇
 * @data 2025/10/8 15:37
 */
@Slf4j
@RestController
public class FileHandleController {
    @Autowired
    private AliYunOSSOperators oss;
    @LogAnno
    @PostMapping("/upload")
    public Result upload(@RequestParam("image") MultipartFile image) {
        log.info("上传文件：{}", image);
        try {
            // 参数校验
            Objects.requireNonNull(image, "文件文能为空");
            Objects.requireNonNull(image.getOriginalFilename(), "文件名不能为空");
            return Result.success(oss.upload(image.getBytes(), UUID.randomUUID() + image.getOriginalFilename().substring(image.getOriginalFilename().lastIndexOf("."))));
        } catch (Exception e) {
            log.error("上传文件失败：{}", e.getMessage());
            return Result.error("上传失败");
        }
    }
}
