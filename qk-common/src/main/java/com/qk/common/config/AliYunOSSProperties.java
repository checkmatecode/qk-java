package com.qk.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author 李智勇
 * @data 2025/10/10 20:01
 */
@Data
@Component
@ConfigurationProperties(prefix = "aliyun.oss")
public class AliYunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;
}
