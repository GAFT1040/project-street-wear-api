package com.academiadedesenvolvedores.project_street_wear.excetions;

import com.academiadedesenvolvedores.project_street_wear.excetions.dto.ExpectionResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExpectionResponseDTO> handleFoundExceprion(NotFoundException ex){
        ExpectionResponseDTO response = new ExpectionResponseDTO(ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ExpectionResponseDTO> handlerConflictExceptions(ConflictException ex){
        ExpectionResponseDTO response = new ExpectionResponseDTO(ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExpectionResponseDTO> handlerExceptions(Exception ex){
        ExpectionResponseDTO response = new ExpectionResponseDTO(ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ExpectionResponseDTO> handlerUnauthorizedExceptions(UnauthorizedException ex){
        ExpectionResponseDTO response = new ExpectionResponseDTO(ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }
}
