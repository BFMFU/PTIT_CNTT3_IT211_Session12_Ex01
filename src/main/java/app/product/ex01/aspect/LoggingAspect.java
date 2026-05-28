package app.product.ex01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // @Before - Áp dụng cho tất cả method trong controller
    @Before("execution(* app.product.ex01.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        logger.info(">>> BEFORE - Method: {} | Parameters: {}", methodName, Arrays.toString(args));
    }

    // @AfterReturning - Áp dụng cho tất cả method trong service
    @AfterReturning(pointcut = "execution(* app.product.ex01.service..*(..))", returning = "result")
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("<<< AFTER RETURNING - Method: {} | Return Value: {}", methodName, result);
    }

    // @Around - Áp dụng cho tất cả method trong controller để đo thời gian thực thi
    @Around("execution(* app.product.ex01.controller..*(..))")
    public Object logAroundControllerMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().getName();
        
        long startTime = System.currentTimeMillis();
        Object result = proceedingJoinPoint.proceed();
        long endTime = System.currentTimeMillis();
        
        long executionTime = endTime - startTime;
        logger.info("⏱️  AROUND - Method: {} | Execution Time: {} ms", methodName, executionTime);
        
        return result;
    }
}

