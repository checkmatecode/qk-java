package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import com.qk.dto.user.UserLoginDTO;
import com.qk.entity.User;
import com.qk.vo.user.UserLoginVO;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/8 11:33
 */
public interface UserService {
    UserLoginVO login(UserLoginDTO dto);

    List<User> listByDept(Integer deptId);

    List<User> listByRole(String roleLabel);

    void updateUser(User user);

    User getUserById(Integer id);

    void deleteUsers(List<Integer> ids);

    void add(User user);

    PageResult<UserDO> list(UserDTO dto);


}
