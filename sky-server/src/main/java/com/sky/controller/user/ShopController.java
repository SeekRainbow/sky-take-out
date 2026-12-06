package com.sky.controller.user;


import com.sky.constant.StatusConstant;
import com.sky.result.Result;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

/**
 * @author Jank
 * @date 2026/12/6 17:46
 */
@RestController("userShopController")
@RequestMapping("/user/shop")
@Api("店铺管理")
@Slf4j
public class ShopController {

    @Autowired
    private RedisTemplate redisTemplate;

    private static final String SHOP_STATUS_KEY = "shopStatus";

    /**
     * 获取店铺信息
     * */
    @GetMapping("/status")
    public Result<Integer> getShop() {
        log.info("获取店铺信息");
        Integer storedStatus = (Integer) redisTemplate.opsForValue().get(SHOP_STATUS_KEY);
        log.info("店铺状态：{}", storedStatus == 1 ? "营业" : "打烊");
        return Result.success(storedStatus);
    }
}
