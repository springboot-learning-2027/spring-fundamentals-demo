package spring.web.example.advices.mvc;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpSession;

@ControllerAdvice(basePackages = { "spring.web.example.controllers.mvc" })
public class MvcResponseControllerAdvice {

    @ExceptionHandler(exception = { Exception.class })
    public String exceptionHandler(Exception exception, HttpSession session) {
        session.setAttribute("message",
                "Error: "
                        + exception.getClass().getName()
                        + ": " + exception.getMessage());
        return "redirect:/mvc";
    }

}
