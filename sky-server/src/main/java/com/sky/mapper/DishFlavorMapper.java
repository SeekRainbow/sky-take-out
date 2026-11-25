package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Jank
 * @date 2026/11/23 13:56
 */
@Mapper
public interface DishFlavorMapper {

    /**
     * 批量插入口味数据
     * @param flavors
     */
    void insertBatch(List<DishFlavor> flavors);

    /**
     * 根据菜品 ID 批量删除口味数据
     * @param dishIds 菜品 ID 列表
     */
    void deleteByDishIdBatch(List<Long> dishIds);

    /**
     * 根据菜品 ID 查询口味数据
     * @param id 菜品 ID
     * @return 口味数据列表
     */
    @Select("SELECT * FROM dish_flavor WHERE dish_id = #{id}")
    List<DishFlavor> getByDishId(Long id);

    /**
     * 根据菜品 ID 删除口味数据
     * @param id 菜品 ID
     */
    @Delete("DELETE FROM dish_flavor WHERE dish_id = #{id}")
    void deleteByDishId(Long id);
}
