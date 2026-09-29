package com.saferoute.api.business.contato;

import com.saferoute.api.model.ContatoEmergencia;
import java.util.List;

public interface ContatoEmergenciaRepositoryCustom {

    List<ContatoEmergencia> listarPorUsuarioAtivo(Long idUsuario);

    long contarContatosAtivosPorUsuario(Long idUsuario);
}
