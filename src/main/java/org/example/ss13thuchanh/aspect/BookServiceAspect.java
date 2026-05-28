package org.example.ss13thuchanh.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Pointcut("execution(* com.example.library.service.*.*(..))")
    public void serviceLayer() {
    }

    @Before("serviceLayer()")
    public void logBefore(JoinPoint joinPoint) {

        log.info("Method bắt đầu: {}", joinPoint.getSignature().getName());

        log.info("Tham số: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "serviceLayer()",
            returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {

        log.info("Method thành công: {}", joinPoint.getSignature().getName());

        log.info("Kết quả trả về: {}", result);
    }

    @AfterThrowing(
            pointcut = "serviceLayer()",
            throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {

        log.error("Lỗi tại method: {}", joinPoint.getSignature().getName());

        log.error("Message lỗi: {}", ex.getMessage());
    }
}
