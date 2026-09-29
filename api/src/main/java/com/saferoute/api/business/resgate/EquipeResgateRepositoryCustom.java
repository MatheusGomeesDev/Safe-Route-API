package com.saferoute.api.business.resgate;

import com.saferoute.api.model.EquipeResgate;
import java.util.List;
import java.util.Optional;

public interface EquipeResgateRepositoryCustom {

    List<EquipeResgate> listarEquipesAtivas();

    Optional<EquipeResgate> buscarEquipeDoUsuario(Long idUsuario);
}
