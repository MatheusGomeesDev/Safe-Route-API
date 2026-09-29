package com.saferoute.api.business.usuario;

import com.saferoute.api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long>, UsuarioRepositoryCustom {

    Optional<Usuario> findByEmailLoginAndFlExclusaoFalse(String emailLogin);

    boolean existsByEmailLoginAndFlExclusaoFalse(String emailLogin);
}
