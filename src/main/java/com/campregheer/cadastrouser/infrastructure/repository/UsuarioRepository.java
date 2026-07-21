package com.campregheer.cadastrouser.infrastructure.repository;

import com.campregheer.cadastrouser.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
//  Aqui usamos o Optinal, pois fica mais simples para tratar uma exeção
    Optional<Usuario> findByEmail(String email);
    @Transactional
    void deleteByEmail(String email);
}
