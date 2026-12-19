package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author Jank
 * @date 2026/12/19 22:58
 */
@Mapper
public interface ShoppingCartMapper {

    /**
     * 根据条件查询购物车列表
     * @param shoppingCart 查询条件
     * @return 符合条件的购物车明细
     */
    List<ShoppingCart> list(ShoppingCart shoppingCart);

    /**
     * 更新购物车数量信息
     * @param shoppingCart 包含明细 ID 和新数量的购物车记录
     */
    @Update("update shopping_cart set number = #{number} where id = #{id}")
    void update(ShoppingCart shoppingCart);

    /**
     * 新增购物车数据
     * @param shoppingCart 购物车明细
     */
    @Insert("insert into shopping_cart (user_id, dish_id, setmeal_id, dish_flavor, name, image, amount, number, create_time) " +
            "values (#{userId}, #{dishId}, #{setmealId}, #{dishFlavor}, #{name}, #{image}, #{amount}, #{number}, #{createTime})")
    void insert(ShoppingCart shoppingCart);

    /**
     * 根据用户ID删除购物车数据
     * @param userId 用户 ID
     */
    @Delete("delete from shopping_cart where user_id = #{userId}")
    void cleanByUserId(Long userId);

    /**
     * 根据 ID 删除购物车数据
     * @param existShoppingCart 购物车明细
     */
    @Delete("delete from shopping_cart where id = #{id}")
    void delete(ShoppingCart existShoppingCart);
}
