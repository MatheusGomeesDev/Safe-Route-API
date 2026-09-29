package com.saferoute.api.business.setor;

import com.saferoute.api.model.SetorBusca;
import java.util.List;

public interface SetorBuscaRepositoryCustom {

    List<SetorBusca> listarPorOcorrencia(Long idOcorrencia);

    List<SetorBusca> listarPorEquipe(Long idEquipe);
}
