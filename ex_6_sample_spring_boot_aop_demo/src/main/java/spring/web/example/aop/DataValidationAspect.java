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
public class DataValidationAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataValidationAspect.class);

    @Pointcut("execution(* spring.web.example.controllers.RestResponseController.updatePerson(..)) && args(personId, ..)"
            + " || execution(* spring.web.example.controllers.RestResponseController.partialUpdatePerson(..)) && args(personId, ..)"
            + " || execution(* spring.web.example.controllers.RestResponseController.deletePerson(..)) && args(personId)")
    public void pointCut(int personId) {

    }

    @Around("pointCut(personId)")
    public Object dataValidation(ProceedingJoinPoint joinPoint, int personId) throws Throwable {

        int updatedPersonId = (personId < 0) ? (-personId) : personId;

        Object[] arguements = joinPoint.getArgs();
        printArguments(arguements, "Data before correcting:"); // Printing before altering ...
        arguements[0] = updatedPersonId;
        printArguments(arguements, "Data after correcting:"); // Printing after altering ...

        Object result = joinPoint.proceed(arguements);

        LOGGER.debug(joinPoint.getSignature().getDeclaringTypeName()
                + "."
                + joinPoint.getSignature().getName()
                + " { personId=" + personId + ", updatedPersonId=" + arguements[0] + "}");

        return result;
    }

    public void printArguments(Object[] objects, String message) {
        String info = "\n" + message + "\n";
        int index = 0;
        for (Object object : objects) {
            info += "args[" + (index++) + "]: " + object + "\n";
        }
        LOGGER.info(info);
    }

}
