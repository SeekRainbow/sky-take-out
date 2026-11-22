package com.sky.aspect;


import com.sky.annotation.AutoFill;
import com.sky.constant.AutoFillConstant;
import com.sky.context.BaseContext;
import com.sky.enumeration.OperationType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * @author Jank
 * @date 2026/11/22 23:09
 * @description 自定义切面
 */
@Component
@Aspect
@Slf4j
public class AutoFillAspect {

    /**
     * 定义一个切入点，切入点表达式为：execution(* com.sky.mapper.*.*(..)) && @annotation(com.sky.annotation.AutoFill)
     */
    @Pointcut("execution(* com.sky.mapper.*.*(..)) && @annotation(com.sky.annotation.AutoFill)")
    public void pointCut() {}

    /**
     * Description: 用于在方法执行前对实体类进行自动填充创建时间、更新时间、创建人、更新人
     * @param joinPoint
     */
    @Before("pointCut()")
    public void autoFill(JoinPoint joinPoint) {

        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        // 获取方法上的AutoFill注解
        AutoFill autoFill = signature.getMethod().getAnnotation(AutoFill.class);
        // 获取注解中的操作类型
        OperationType operationType = autoFill.value();

        // 获取方法参数
        Object[] args = joinPoint.getArgs();
        if (args == null || args.length == 0) {
            return;
        }
        // 获取方法参数中的实体类
        Object entity = args[0];

        // 从当前线程上下文中获取登录员工 ID
        Long currentId = BaseContext.getCurrentId();
        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();

        // 通过反射获取实体类中的set方法并调用，完成自动填充
        try {
            Method setMethod = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
            setMethod.invoke(entity, now);
            setMethod = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);
            setMethod.invoke(entity, currentId);
            if (operationType == OperationType.INSERT) {
                setMethod = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_TIME, LocalDateTime.class);
                setMethod.invoke(entity, now);
                setMethod = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_USER, Long.class);
                setMethod.invoke(entity, currentId);
            }
        } catch (Exception e) {
            log.error("自动填充失败", e);
        }

    }

}
