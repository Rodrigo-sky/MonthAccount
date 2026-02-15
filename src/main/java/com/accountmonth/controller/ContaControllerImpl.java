package com.accountmonth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.accountmonth.gen.api.ContaApi;
import com.accountmonth.gen.model.ContaResponse;

@RestController
public class ContaControllerImpl implements ContaApi {

    @Override
    public ResponseEntity<ContaResponse> contaGet() {
        
        return ResponseEntity.ok(ContaResponse.builder().build());
    }

}
