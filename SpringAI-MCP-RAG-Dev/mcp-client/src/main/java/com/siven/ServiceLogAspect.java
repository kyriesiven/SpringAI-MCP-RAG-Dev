package com.siven;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

@Component
@Slf4j
@Aspect
public class ServiceLogAspect {

    /**
     *execution 切面表达式
     *      * 返回任意类型，比如 void，object，list等
     *      serviceimpl 指定包名，要去具体切入切面的位置（某个java class所找的包位置）
     *      ..     可以匹配到当前包以及它的子包
     *      *      可以匹配当前包和子包下的java class
     *      .      无意义
     *      *      代表任意的方法名
     *      (..)   代表方法名的参数，这个参数是可以被传入的，也可以无参数
     *
     */

    // StopWatch秒表时间优雅统计
    @Around("execution(* com.siven.service.impl..*.*(..))")
    public Object recordTimesLog(ProceedingJoinPoint joinPoint) throws Throwable {

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        Object proceed = joinPoint.proceed();  // 切面且点
        String point = joinPoint.getTarget().getClass().getName()
                + "."
                + joinPoint.getSignature().getName();

        stopWatch.stop();

        Long takeTime = stopWatch.getTotalTimeMillis();

        if(takeTime > 3000) {
            log.error("{} 耗时偏长 {} 毫秒", point, takeTime);
        } else if (takeTime > 2000) {
            log.warn("{} 耗时中等 {} 毫秒", point, takeTime);
        }else{
            log.info("{} 耗时 {} 毫秒", point, takeTime);
        }

        return proceed;

    }


//    public Object recordTimesLog(ProceedingJoinPoint joinPoint) throws Throwable {
//
//        long begin = System.currentTimeMillis();
//
//        Object proceed = joinPoint.proceed();
//        String point = joinPoint.getTarget().getClass().getName()
//                        + "."
//                        + joinPoint.getSignature().getName();
//
//        long end = System.currentTimeMillis();
//
//        Long takeTime = end - begin;
//        if(takeTime > 3000) {
//            log.error("{} 耗时偏长 {} 毫秒", point, takeTime);
//        } else if (takeTime > 2000) {
//            log.warn("{} 耗时中等 {} 毫秒", point, takeTime);
//        }else{
//            log.info("{} 耗时 {} 毫秒", point, takeTime);
//        }
//
//        return proceed;
//
//    }
}
