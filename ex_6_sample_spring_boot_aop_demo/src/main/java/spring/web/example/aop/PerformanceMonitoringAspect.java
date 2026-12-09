package spring.web.example.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceMonitoringAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMonitoringAspect.class);

    @Pointcut("execution(* spring.web.example.repositories.Database.*(..))")
    public void pointCutForRepositoryLayer() {

    }

    @Pointcut("execution(* spring.web.example.services.ReadWriteService.*(..))")
    public void pointCutForServiceLayer() {

    }

    @Pointcut("execution(* spring.web.example.controllers.RestResponseController.*(..))")
    public void pointCutForControllerLayer() {

    }

    @Around("pointCutForRepositoryLayer() || pointCutForServiceLayer() || pointCutForControllerLayer()")
    public Object printMethodExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            LOGGER.debug(joinPoint.getSignature().getDeclaringTypeName()
                    + "."
                    + joinPoint.getSignature().getName()
                    + " <<-- Method Execution Time: " + executionTime + " milliseconds -->> ");

        }
    }

}
