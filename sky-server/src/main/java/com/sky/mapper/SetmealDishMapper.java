package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Jank
 * @date 2026/11/30 23:35
 */
@Mapper
public interface SetmealDishMapper {
    /**
     * 批量插入
     * @param setmealDishes
     */
    void insertBatch(List<SetmealDish> setmealDishes);

    /**
     * 根据套餐id查询套餐菜品
     * @param setmealId
     * @return
     */
    @Select("SELECT * FROM setmeal_dish WHERE setmeal_id = #{setmealId}")
    List<SetmealDish> listBySetmealId(long setmealId);

    /**
     * 根据套餐id删除套餐菜品
     * @param ids
     */
    void deleteBySetmealIds(List<Long> ids);

    /**
     * 查询套餐中不能删除的菜品
     * @param id
     * @return
     */
    int queryUnableDishId(Long id);

    /**
     * 根据菜品id查询包含该菜品的套餐数量
     * @param id
     * @return
     */
    int countSetmealByDishId(Long id);

    /**
     * 根据菜品id查询包含该菜品的启售套餐数量
     * @param id
     * @return
     */
    int countOnSaleSetmealByDishId(Long id);
}
