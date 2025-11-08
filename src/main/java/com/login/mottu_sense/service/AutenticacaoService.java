package com.login.mottu_sense.service;

import com.login.mottu_sense.model.CadastroModel;
import com.login.mottu_sense.model.LoginModel;
import com.login.mottu_sense.repository.Autenticacaorepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class AutenticacaoService {

    private final Autenticacaorepository autenticacaorepository;

    public AutenticacaoService(Autenticacaorepository autenticacaorepository) {
        this.autenticacaorepository = autenticacaorepository;
    }

    public boolean login(LoginModel loginModel) {
        Optional<CadastroModel> byLogin = autenticacaorepository.findByLogin(loginModel.getLogin());
        return byLogin.filter(cadastroModel ->
                loginModel.getSenha() != null &&
                loginModel.getSenha().equals(cadastroModel.getSenha())).isPresent();
    }

    public void cadastrar(CadastroModel cadastroModel) {
        autenticacaorepository.save(cadastroModel);
    }
}
