package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @author Jank
 * @date 2026/11/21 17:55
 */
@Mapper
public interface SetmealMapper {
    // 根据分类id统计套餐数量
    @Select("SELECT COUNT(*) FROM setmeal WHERE category_id = #{id}")
    int countSetmealByCategoryId(long id);
}
