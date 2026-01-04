package com.example.memo.exception;

public class MemoNotFoundException extends RuntimeException {
    
    public MemoNotFoundException(String message) {
        super(message);
    }
    
    public MemoNotFoundException(Long id) {
        super("Memo with id " + id + " not found");
    }
}

