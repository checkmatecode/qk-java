package com.qk.management.oss;

import com.qk.management.util.AliYunOSSOperators;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author 李智勇
 * @data 2025/10/10 11:13
 */
@SpringBootTest
public class AliYunOSSOperatorsTests {
    @Autowired
    private AliYunOSSOperators oss;

    @Test
    public void testUpload() throws Exception {
        String url = oss.upload("hello world".getBytes(), "test.txt");
        System.out.println(url);
    }
}
