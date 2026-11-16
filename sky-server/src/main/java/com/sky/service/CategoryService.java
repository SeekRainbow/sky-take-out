package com.sky.service;

import com.sky.dto.CategoryPageQueryDTO;
import com.sky.result.PageResult;

/**
 * @author Jank
 * @date 2026/11/16 22:26
 */
public interface CategoryService {

    /**
     * 分页查询分类
     * @param  categoryPageQueryDTO
     * @return
     */
    PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);
}
