package com.qk.management.mapper;

import com.qk.entity.Dept;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/9/29 10:55
 */
@Mapper
public interface DeptMapper {
    @Select("select * from dept where id = #{id}")
    Dept selectById(Integer id);

    Integer count(@Param("name") String name,
                  @Param("status") Integer status);

    List<Dept> selectByPage(
            @Param("name") String name,
            @Param("status") Integer status,
            @Param("offset") Integer offset,
            @Param("pageSize") Integer pageSize);

    @Insert("insert into dept(name,status,create_time,update_time) values(#{name},#{status},#{createTime},#{updateTime})")
    void insert(Dept dept);
}
