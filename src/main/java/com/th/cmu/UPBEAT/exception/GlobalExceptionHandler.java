package com.th.cmu.UPBEAT.exception;

import com.th.cmu.UPBEAT.parser.Parser;
import com.th.cmu.UPBEAT.parser.EvalError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Parser.SyntaxError.class)
    public ResponseEntity<String> handleSyntaxError(Parser.SyntaxError ex) {
        return new ResponseEntity<>("Syntax Error: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EvalError.class)
    public ResponseEntity<String> handleEvalError(EvalError ex) {
        return new ResponseEntity<>("Evaluation Error: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex) {
        return new ResponseEntity<>("Error: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
