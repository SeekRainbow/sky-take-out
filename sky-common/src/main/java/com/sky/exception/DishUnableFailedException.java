package com.sky.exception;

/**
 * @author Jank
 * @date 2026/12/1 23:21
 */
/**
 * 菜品下架失败异常
 */
public class DishUnableFailedException extends BaseException {
    public DishUnableFailedException() {}

    public DishUnableFailedException(String message) {
        super(message);
    }
}
