package com.saferoute.api.business.contato;

import com.saferoute.api.model.ContatoEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContatoEmergenciaRepository extends JpaRepository<ContatoEmergencia, Long>, ContatoEmergenciaRepositoryCustom {
}
