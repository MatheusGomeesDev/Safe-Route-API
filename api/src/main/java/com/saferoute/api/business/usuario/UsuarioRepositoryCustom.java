package com.saferoute.api.business.usuario;

import com.saferoute.api.model.Usuario;
import java.util.Optional;

public interface UsuarioRepositoryCustom {

    Optional<Usuario> buscarPorEmailAtivo(String emailLogin);
}
