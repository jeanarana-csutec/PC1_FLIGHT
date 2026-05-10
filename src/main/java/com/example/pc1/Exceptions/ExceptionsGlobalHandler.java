package com.example.pc1.Exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.net.URI;

@ControllerAdvice
public class ExceptionsGlobalHandler {
    @ExceptionHandler (FlightException.class)
    public ProblemDetail handleGeneralExceptiontoFlight(FlightException e, HttpServletRequest R){
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setTitle("Request invalido");
        problemDetail.setDetail(e.getMessage());
        problemDetail.setInstance(URI.create(R.getRequestURI()));
        return problemDetail;
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex){

        String mensaje = ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        pd.setTitle("Error de validación");
        pd.setDetail(mensaje);

        return pd;
    }
    @ExceptionHandler (UserException.class)
    public ProblemDetail handleGeneralExceptiontoUser(UserException e, HttpServletRequest R){
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setTitle("Request invalido");
        problemDetail.setDetail(e.getMessage());
        problemDetail.setInstance(URI.create(R.getRequestURI()));
        return problemDetail;
    }
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGenericException(Exception e, HttpServletRequest r) {
        ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        pd.setTitle("Error interno");
        pd.setDetail(e.getMessage());
        pd.setInstance(URI.create(r.getRequestURI()));
        return pd;
    }
}