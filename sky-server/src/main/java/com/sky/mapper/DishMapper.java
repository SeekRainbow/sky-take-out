package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @author Jank
 * @date 2026/11/21 17:50
 */
@Mapper
public interface DishMapper {
    // 根据分类id统计菜品数量
    @Select("SELECT COUNT(*) FROM dish WHERE category_id = #{id}")
    int countDishByCategoryId(long id);
}
