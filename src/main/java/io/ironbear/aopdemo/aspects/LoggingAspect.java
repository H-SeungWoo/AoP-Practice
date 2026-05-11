package io.ironbear.aopdemo.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    // Spel
//    @Around("execution(public void io.ironbear.aopdemo.service.AopService.logic())")
    @Around("@annotation(io.ironbear.aopdemo.config.Logging)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable{

        log.info("[LoggingAspect] 횡돤 관심사 로깅 시작");
        Object result = joinPoint.proceed();
        log.info("[LoggingAspect] 횡돤 관심사 로깅 끝");

        return result;
    }


}