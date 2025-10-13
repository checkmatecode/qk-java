package com.qk.management.mapper;

import com.qk.dto.activity.ActivityDTO;
import com.qk.entity.Activity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/10/9 15:22
 */
@Mapper
public interface ActivityMapper {
    @Select("select * from activity where type = #{type}")
    List<Activity> selectByType(Integer type);

    void update(Activity activity);

    @Select("select * from activity where id = #{id}")
    Activity selectById(Integer id);

    @Delete("delete from activity where id = #{id}")
    void deleteById(Integer id);

    void insert(Activity activity);

    List<Activity> selectByPage(ActivityDTO dto);


}
