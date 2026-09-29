package com.saferoute.api.business.atividade;

import com.saferoute.api.model.Atividade;
import java.util.List;
import java.util.Optional;

public interface AtividadeRepositoryCustom {

    List<Atividade> listarHistoricoPorUsuario(Long idUsuario);

    Optional<Atividade> buscarAtividadeAtivaPorUsuario(Long idUsuario);

    List<Atividade> listarFinalizadasPorTrilhaRegiao(String trilhaRegiao);
}
