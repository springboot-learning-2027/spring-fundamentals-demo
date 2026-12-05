package spring.web.example.advices.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpSession;
import spring.web.example.dtos.RestResponseDTO;
import spring.web.example.dtos.error.ErrorDetailsDTO;
import spring.web.example.services.ReadWriteService;

@RestControllerAdvice(basePackages = { "spring.web.example.controllers.rest" })
public class RestResponseControllerAdvice {

        private final ReadWriteService service;

        @ExceptionHandler(exception = { Exception.class })
        public ResponseEntity<RestResponseDTO> exceptionHandler(
                        Exception exception,
                        HttpSession session) {

                ErrorDetailsDTO errorDetails = new ErrorDetailsDTO(
                                exception.getClass().getName(),
                                exception.getMessage());

                RestResponseDTO response = new RestResponseDTO(
                                "OPERATION FAILED",
                                service.personCount(),
                                service.nextPersonId(),
                                service.getAllPersons(),
                                errorDetails);

                return new ResponseEntity<>(response, HttpStatus.EXPECTATION_FAILED);
        }

        @Autowired
        public RestResponseControllerAdvice(ReadWriteService service) {
                this.service = service;
        }

}
