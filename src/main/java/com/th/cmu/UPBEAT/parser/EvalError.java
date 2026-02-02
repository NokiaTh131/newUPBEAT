package com.th.cmu.UPBEAT.parser;
import com.th.cmu.UPBEAT.model.*;

public class EvalError extends Throwable {
    public EvalError(String message) {
        super(message);
    }
}