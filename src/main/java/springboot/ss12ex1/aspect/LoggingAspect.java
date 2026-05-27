package springboot.ss12ex1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* springboot.ss12ex1.controller.*.*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {

        System.out.println("========== BEFORE ==========");

        System.out.println(
                "Method: " + joinPoint.getSignature().getName()
        );

        System.out.println(
                "Arguments: " +
                        Arrays.toString(joinPoint.getArgs())
        );
    }

    @AfterReturning(
            pointcut = "execution(* springboot.ss11ex1.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(
            org.aspectj.lang.JoinPoint joinPoint,
            Object result
    ) {

        System.out.println("========== AFTER RETURNING ==========");

        System.out.println(
                "Method: " + joinPoint.getSignature().getName()
        );

        System.out.println(
                "Return: " + result
        );
    }

    @Around("execution(* springboot.ss11ex1.controller.*.*(..))")
    public Object logExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("========== AROUND ==========");

        System.out.println(
                joinPoint.getSignature().getName()
                        + " executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}