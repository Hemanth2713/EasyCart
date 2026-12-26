package com.example.EasyCart.Exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    public ResponseEntity<String> handleUserNotFound(UserNotFoundException exception){
        log.warn("Handling User Not Found Exception : {}",exception.getMessage());
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleUserFound(UserNotFoundException exception){
        log.warn("Handling User Found Exception : {}",exception.getMessage());
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleCategoryNotFound(CategoryNotFoundException exception){
        log.warn("Handling Category Not Found Exception : {}",exception.getMessage());
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleCategoryFound(CategoryFoundException exception){
        log.warn("Handling Category Found Exception : {}",exception.getMessage());
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleProductFoundException(ProductFoundException exception){
        log.warn("Handling Product Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleProductNotFoundException(ProductNotFoundException exception){
        log.warn("Handling Product Not Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleCartFoundException(CartFoundException exception){
        log.warn("Handling Cart Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleCartNotFoundException(CartNotFoundException exception){
        log.warn("Handling Cart Not Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleCartItemFoundException(CartItemFoundException exception){
        log.warn("Handling Cart-Item Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleCartItemNotFoundException(CartItemNotFoundException exception){
        log.warn("Handling Cart-Item Not Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleAddressNotFoundException(AddressNotFoundException exception){
        log.warn("Handling Address Not Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleOrderItemNotFoundException(OrderItemNotFoundException exception){
        log.warn("Handling Order-Item Not Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> handleOrderNotFoundException(OrderNotFoundException exception){
        log.warn("Handling Order Not Found Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }


    public ResponseEntity<String> handlePasswordMisMatchException(PasswordMisMatchException exception){
        log.warn("Handling Password Mis-Match Exception : {}",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

}
