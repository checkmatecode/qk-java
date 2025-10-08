package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;

/**
 * @author 李智勇
 * @data 2025/10/8 11:33
 */
public interface UserService {
    PageResult<UserDO> list(UserDTO dto);
}
