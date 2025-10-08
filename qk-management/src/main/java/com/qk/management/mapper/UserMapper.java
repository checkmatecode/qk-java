package com.qk.management.mapper;

import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/8 11:33
 */
@Mapper
public interface UserMapper {
    List<UserDO> selectByPage(UserDTO dto);
}
