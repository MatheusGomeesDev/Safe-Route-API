package com.saferoute.api.business.setor;

import com.saferoute.api.model.SetorBusca;
import java.util.List;
import java.util.Optional;

public interface SetorBuscaRepositoryCustom {

    List<SetorBusca> listarPorOcorrencia(Long idOcorrencia);

    List<SetorBusca> listarPorEquipe(Long idEquipe);

    Optional<SetorBusca> buscarPorOcorrenciaLinhaColuna(Long idOcorrencia, Integer linha, Integer coluna);
}
