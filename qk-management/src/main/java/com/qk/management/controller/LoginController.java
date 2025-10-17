package com.qk.management.controller;

import com.qk.common.Result;
import com.qk.dto.user.UserLoginDTO;
import com.qk.management.aop.anno.LogAnno;
import com.qk.management.service.UserService;
import com.qk.vo.user.UserLoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
/**
 * @author 李智勇
 * @data 2025/10/10 15:58
 */
@RestController
public class LoginController {
    @Autowired
    private UserService userService;
    @LogAnno
    @PostMapping("/login")
    public Result login(@RequestBody UserLoginDTO dto) {
        UserLoginVO vo = userService.login(dto);
        return Result.success(vo);
    }
}
