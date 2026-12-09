package spring.web.example.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

        private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

        @Before("execution(* spring.web.example.repositories.Database.*(..))"// )
                        + " || execution(* spring.web.example.services.ReadWriteService.*(..))" // )
                        + " || execution(* spring.web.example.controllers.RestResponseController.*(..))")
        public void methodCalled(JoinPoint joinPoint) {
                LOGGER.debug(joinPoint.getSignature().getDeclaringTypeName()
                                + "." + joinPoint.getSignature().getName()
                                + " << -- Method Execution Started -- >> ");
        }

        @After("execution(* spring.web.example.repositories.Database.*(..))"// )
                        + " || execution(* spring.web.example.services.ReadWriteService.*(..))"// )
                        + " || execution(* spring.web.example.controllers.RestResponseController.*(..))")
        public void methodExecuted(JoinPoint joinPoint) {
                LOGGER.debug(joinPoint.getSignature().getDeclaringTypeName()
                                + "." + joinPoint.getSignature().getName()
                                + " <<-- Method Execution Completed -- >> ");
        }

        @AfterReturning("execution(* spring.web.example.repositories.Database.*(..))"// )
                        + " || execution(* spring.web.example.services.ReadWriteService.*(..))"// )
                        + " || execution(* spring.web.example.controllers.RestResponseController.*(..))")
        public void methodComputedAndDataReturned(JoinPoint joinPoint) {
                LOGGER.debug(joinPoint.getSignature().getDeclaringTypeName()
                                + "." + joinPoint.getSignature().getName()
                                + " <<-- Method Computation Completed | Computed Data Returned (If Any)-- >> ");
        }

        @AfterThrowing(pointcut = "execution(* spring.web.example.repositories.Database.*(..))"// )
                        + " || execution(* spring.web.example.services.ReadWriteService.*(..))"// )
                        + " || execution(* spring.web.example.controllers.RestResponseController.*(..))", throwing = "error")
        public void methodThrownError(JoinPoint joinPoint, Throwable error) {
                LOGGER.error("\n\n" + joinPoint.getSignature().getDeclaringTypeName()
                                + "." + joinPoint.getSignature().getName()
                                + " <<-- Method Thrown Error -->> "
                                + error.getClass().getName() + ": " + error.getMessage() + "\n\n");
        }

}
