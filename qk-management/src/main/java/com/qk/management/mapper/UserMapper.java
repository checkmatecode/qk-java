package com.qk.management.mapper;

import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import com.qk.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/8 11:33
 */
@Mapper
public interface UserMapper {
    @Select("select * from user where dept_id = #{id}")
    List<User> selectByDeptId(Integer deptId);

    @Select("select * from user where role_id = #{id}")
    List<User> selectByRoleId(Integer id);

    @Select("select * from user where username = #{username}")
    User selectByUsername(String username);

    void update(User user);

    @Select("select * from user where id = #{id}")
    User selectById(Integer id);

    void deleteByIds(List<Integer> ids);

    void insert(User user);

    List<UserDO> selectByPage(UserDTO dto);


}
