package com.saferoute.api.business.localizacao;

import com.saferoute.api.model.LocalizacaoGps;
import java.util.List;
import java.util.Optional;

public interface LocalizacaoGpsRepositoryCustom {

    List<LocalizacaoGps> listarPorAtividade(Long idAtividade);

    Optional<LocalizacaoGps> buscarUltimaLocalizacaoPorAtividade(Long idAtividade);
}
