package com.user.service.UserService.exceptions;

import com.user.service.UserService.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


//all project ke centralised exception handler ban jaye iske liye hame @RestControllerAdvice annotation use karenge
@RestControllerAdvice
public class GlobalExceptionHandler {


    //is method ko ham kaise bataye ki kab chalna hai  kahi bhi resource not found ho kahi bhi
    //to iske liye @ExceptionalHandler annotation use karte hai or apne exception as a prameter pass karva denge

    @ExceptionHandler(ResourceNotFoundException.class)//pure project me jab resource not found exception aayega ot ye method chal jayega or jo exception generate hua hai uska object ex me aa jayega
    public ResponseEntity<ApiResponse> handleResourceNotFoundException (ResourceNotFoundException ex ){
       String message= ex.getMessage();//ex object se message ko get karega
       //ApiResponse response= ApiResponse.builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();

        ApiResponse response = new ApiResponse();
        response.setMessage(message);
        response.setSuccess(true);
                response.setStatus(HttpStatus.NOT_FOUND);
      return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
}
