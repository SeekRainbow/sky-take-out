package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;

import java.util.List;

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

    /**
     * 修改套餐
     * @param setmealDTO 套餐数据传输对象
     */
    void updateSetmeal(SetmealDTO setmealDTO);

    /**
     * 根据id查询套餐
     * @param id 套餐id
     * @return
     */
    SetmealVO getById(Long id);

    /**
     * 修改套餐状态
     * @param status 状态
     * @param id 套餐id
     */
    void updateStatus(Integer status, Long id);

    /**
     * 删除套餐
     * @param ids 套餐id
     */
    void deleteSetmeal(List<Long> ids);

    /**
     * 条件查询
     * @param setmeal
     * @return
     */
    List<Setmeal> list(Setmeal setmeal);

    /**
     * 根据id查询菜品选项
     * @param id
     * @return
     */
    List<DishItemVO> getDishItemById(Long id);


}
