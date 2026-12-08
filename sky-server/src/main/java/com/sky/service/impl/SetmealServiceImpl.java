package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.exception.BaseException;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.exception.SetmealEnableFailedException;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.SetmealService;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import com.sky.mapper.SetmealDishMapper;
import org.springframework.transaction.annotation.Transactional;


/**
 * @author Jank
 * @date 2026/11/30 22:37
 */
@Service
public class SetmealServiceImpl implements SetmealService {

    @Autowired
    private SetmealMapper setmealMapper;

    @Autowired
    private SetmealDishMapper setmealDishMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 分页查询
     * @param setmealPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO) {
        // 分页查询
        PageHelper.startPage(setmealPageQueryDTO.getPage(), setmealPageQueryDTO.getPageSize());
        // 查询分页结果
        Page<SetmealVO> page = setmealMapper.pageQuery(setmealPageQueryDTO);

        // 获取总条数
        long total = page.getTotal();
        // 获取分页结果
        List<SetmealVO> setmealVOs = page.getResult();
        // 遍历分页结果，设置套餐菜品信息
        setmealVOs.forEach(setmealVO -> {
            long setmealId = setmealVO.getId();
            List<SetmealDish> setmealDishes = setmealDishMapper.listBySetmealId(setmealId);
            setmealVO.setSetmealDishes(setmealDishes);
        });

        return new PageResult(total, setmealVOs);
    }


    /**
     * 保存套餐信息
     * @param setmealDTO
     */
    @Override
    @Transactional
    public void saveSetmeal(SetmealDTO setmealDTO) {
        // 保存套餐基本信息
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO, setmeal);
        setmeal.setStatus(StatusConstant.DISABLE);
        setmealMapper.insert(setmeal);

        // 保存套餐菜品信息
        // 获取套餐id
        Long id = setmeal.getId();
        // 获取套餐菜品信息
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        // 设置套餐id
        for (SetmealDish setmealDish : setmealDishes) {
            setmealDish.setSetmealId(id);
        }
        // 批量保存套餐菜品信息
        setmealDishMapper.insertBatch(setmealDishes);
    }

    /**
     * 根据id查询套餐
     * @param id
     * @return
     */
    @Override
    public SetmealVO getById(Long id) {
        // 根据id查询套餐基本信息
        Setmeal setmeal = setmealMapper.getById(id);
        // 根据套餐id查询套餐菜品信息
        List<SetmealDish> setmealDishes = setmealDishMapper.listBySetmealId(id);
        // 获取套餐分类
        String categoryName = categoryMapper.getCategoryNameById(setmeal.getCategoryId());

        // 封装套餐信息
        SetmealVO setmealVO = new SetmealVO();
        setmealVO.setCategoryName(categoryName);
        BeanUtils.copyProperties(setmeal, setmealVO);
        setmealVO.setSetmealDishes(setmealDishes);
        return setmealVO;
    }

    /**
     * 修改套餐信息
     * @param setmealDTO
     */
    @Override
    @Transactional
    public void updateSetmeal(SetmealDTO setmealDTO) {
        // 修改套餐基本信息
        Setmeal setmeal = setmealMapper.getById(setmealDTO.getId());
        if (setmeal == null) {
            throw new BaseException(MessageConstant.SETMEAL_NOT_FOUND);
        }
        if (StatusConstant.ENABLE.equals(setmeal.getStatus())) {
            // 当前套餐正在起售中，先停用当前套餐
            throw new SetmealEnableFailedException(MessageConstant.SETMEAL_ON_SALE);
        }
        BeanUtils.copyProperties(setmealDTO, setmeal);
        setmeal.setStatus(null);
        setmealMapper.update(setmeal);

        // 删除原套餐菜品信息
        setmealDishMapper.deleteBySetmealIds(Arrays.asList(setmealDTO.getId()));
        // 添加新套餐菜品信息
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        // 设置套餐id
        for (SetmealDish setmealDish : setmealDishes) {
            setmealDish.setSetmealId(setmealDTO.getId());
        }
        // 批量保存新套餐菜品信息
        setmealDishMapper.insertBatch(setmealDishes);
    }

    /**
     * 修改套餐状态
     * @param status
     * @param id
     */
    @Override
    public void updateStatus(Integer status, Long id) {
        // 如果套餐状态为启用，检查套餐中是否包含不能提供的菜品
        if (StatusConstant.ENABLE == status) {
            int count = setmealDishMapper.queryUnableDishId(id);
            if (count > 0) {
                throw new SetmealEnableFailedException(MessageConstant.SETMEAL_ENABLE_FAILED);
            }
        }

        // 根据id修改套餐状态
        Setmeal setmeal = new Setmeal();
        setmeal.setStatus(status);
        setmeal.setId(id);

        // 复用update方法
        setmealMapper.update(setmeal);
    }

    /**
     * 删除套餐
     * @param ids
     */
    @Override
    @Transactional
    public void deleteSetmeal(List<Long> ids) {
        // 查询可删除的套餐
        List<Long> availableIds = setmealMapper.getAvailableIds(ids);
        if (availableIds.isEmpty()) {
            throw new DeletionNotAllowedException(MessageConstant.SETMEAL_ON_SALE);
        }
        // 删除套餐菜品信息
        setmealDishMapper.deleteBySetmealIds(availableIds);
        // 删除套餐信息
        setmealMapper.deleteSetmeals(availableIds);
    }

    /**
     * 条件查询
     * @param setmeal
     * @return
     */
    public List<Setmeal> list(Setmeal setmeal) {
        List<Setmeal> list = setmealMapper.list(setmeal);
        return list;
    }

    /**
     * 根据id查询菜品选项
     * @param id
     * @return
     */
    public List<DishItemVO> getDishItemById(Long id) {
        return setmealMapper.getDishItemBySetmealId(id);
    }
}
