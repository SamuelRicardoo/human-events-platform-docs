package com.events.br.authservice.adapters.in.controller;

import com.events.br.authservice.shared.response.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public abstract class BaseController {

    protected <T> ResponseEntity<BaseResponse<T>> ok(T data) {
        return ResponseEntity.ok(new BaseResponse<>("sucesso", true,data));
    }

    protected <T> ResponseEntity<BaseResponse<T>> created(String message, T data) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new BaseResponse<>("Criado com sucesso", true,data));
    }

    protected <T> ResponseEntity<BaseResponse<Void>> error(String message, HttpStatus status) {
        return ResponseEntity.status(status).body(new BaseResponse<>(message,false,null));
    }
}
