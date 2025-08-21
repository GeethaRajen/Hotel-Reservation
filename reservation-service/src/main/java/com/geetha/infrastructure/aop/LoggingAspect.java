package com.geetha.infrastructure.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class LoggingAspect {

    @Pointcut("execution(public * com.geetha.application.controller..*.*(..))")
    public void controllerMethods(){}

    @Before("controllerMethods()")
    public void logMethodStart(JoinPoint joinPoint){
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String method = joinPoint.getSignature().getName();
        Object[] input = joinPoint.getArgs();
        log.info("Executing {}.{} for input {}",className,method, input);
    }
}
