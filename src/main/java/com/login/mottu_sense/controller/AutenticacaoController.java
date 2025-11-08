package com.login.mottu_sense.controller;

import com.login.mottu_sense.model.CadastroModel;
import com.login.mottu_sense.model.LoginModel;
import com.login.mottu_sense.service.AutenticacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mottusense/auth")
public class AutenticacaoController {

    private final AutenticacaoService autenticacaoService;

    public AutenticacaoController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@RequestBody  LoginModel loginModel) {

        boolean userExists = autenticacaoService.login(loginModel);
        if (userExists) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

    }

    @PostMapping("/cadastro")
    public ResponseEntity<Void> cadastrar(@RequestBody  CadastroModel cadastroModel) {
        autenticacaoService.cadastrar(cadastroModel);
        return ResponseEntity.noContent().build();
    }
}
