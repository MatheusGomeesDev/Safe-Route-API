package com.saferoute.api.business.ocorrencia;

import com.saferoute.api.model.OcorrenciaEmergencia;
import java.util.List;
import java.util.Optional;

public interface OcorrenciaEmergenciaRepositoryCustom {

    List<OcorrenciaEmergencia> listarOcorrenciasAtivas();

    List<OcorrenciaEmergencia> listarPorUsuarioVitima(Long idUsuario);

    Optional<OcorrenciaEmergencia> buscarOcorrenciaAtivaPorAtividade(Long idAtividade);

    Optional<OcorrenciaEmergencia> buscarPorIdComDetalhes(Long idOcorrencia);
}
