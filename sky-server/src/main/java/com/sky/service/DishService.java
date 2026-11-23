package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;

/**
 * @author Jank
 * @date 2026/11/23 13:48
 */

public interface DishService {
    /**
     * 新增菜品
     * @param dishDTO 菜品信息
     */
    void saveDish(DishDTO dishDTO);

    /**
     * 菜品分页查询
     *
     * @param dishPageQueryDTO 菜品分页查询参数
     * @return 菜品分页查询结果
     */
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);
}
