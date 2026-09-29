package com.saferoute.api.business.pontocolaborativo;

import com.saferoute.api.model.PontoColaborativo;
import java.util.List;

public interface PontoColaborativoRepositoryCustom {

    List<PontoColaborativo> listarPontosAtivos();

    List<PontoColaborativo> listarPontosPorTipoAtivos(String tipoPonto);
}
