package com.accountmonth.controller;

import com.accountmonth.gen.api.InternalApi;
import com.accountmonth.gen.model.ContaResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InternalControllerImpl implements InternalApi {

    @Override
    public ResponseEntity<ContaResponse> getConta() {
        return ResponseEntity.ok(new ContaResponse());
    }

    @Override
    public ResponseEntity<String> postEnvio() {
        return null;
    }
}
