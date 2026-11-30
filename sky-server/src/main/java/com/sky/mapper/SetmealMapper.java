package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationType;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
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

    // 根据菜品id统计套餐数量
    @Select("SELECT COUNT(*) FROM setmeal_dish WHERE dish_id = #{dishId}")
    int countSetmealByDishId(long dishId);

    // 分页查询套餐
    Page<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    // 新增套餐
    @AutoFill(OperationType.INSERT)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("INSERT INTO setmeal (name, category_id, price, description, image, create_time, update_time, create_user, update_user, status) " +
            "VALUES (#{name}, #{categoryId}, #{price}, #{description}, #{image}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser}, #{status})")
    void insert(Setmeal setmeal);
}
