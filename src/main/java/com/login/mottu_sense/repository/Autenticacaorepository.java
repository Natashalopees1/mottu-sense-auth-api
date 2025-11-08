package com.login.mottu_sense.repository;

import com.login.mottu_sense.model.CadastroModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface Autenticacaorepository extends JpaRepository<CadastroModel, Integer> {

    Optional<CadastroModel> findByLogin(String login);
}
