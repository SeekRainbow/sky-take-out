package com.sky.controller.admin;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

/**
 * @author Jank
 * @date 2026/12/6 17:46
 */
@RestController("adminShopController")
@RequestMapping("/admin/shop")
@Api("店铺管理")
@Slf4j
public class ShopController {

    @Autowired
    private RedisTemplate redisTemplate;

    private static final String SHOP_STATUS_KEY = "shopStatus";

    /**
     * 修改店铺状态
     * */
    @PutMapping("/{status}")
    public Result updateStatus(@PathVariable Integer status) {
        log.info("修改店铺状态：{}", status == 1 ? "营业" : "打烊");
        redisTemplate.opsForValue().set(SHOP_STATUS_KEY, status);
        return Result.success();
    }

    /**
     * 获取店铺信息
     * */
    @GetMapping("/status")
    public Result<Integer> getShop() {
        log.info("获取店铺信息");
        Integer shopStatus = (Integer) redisTemplate.opsForValue().get(SHOP_STATUS_KEY);
        log.info("店铺状态：{}", shopStatus == 1 ? "营业" : "打烊");
        return Result.success(shopStatus);
    }
}
