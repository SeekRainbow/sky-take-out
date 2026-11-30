package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.result.PageResult;

/**
 * @author Jank
 * @date 2026/11/30 22:36
 */
public interface SetmealService {
    /**
     * 套餐分页查询
     * @param setmealPageQueryDTO 套餐分页查询数据传输对象
     * @return
     */
    PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 新增套餐
     * @param setmealDTO 套餐数据传输对象
     */
    void saveSetmeal(SetmealDTO setmealDTO);
}
