package com.saferoute.api.business.perfil;

import com.saferoute.api.enums.TipoPerfilEnum;
import com.saferoute.api.model.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    Optional<Perfil> findByNomePerfilAndFlExclusaoFalse(TipoPerfilEnum nomePerfil);
}
