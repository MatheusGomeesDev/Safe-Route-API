package com.saferoute.api.business.ocorrencia;

import com.saferoute.api.model.OcorrenciaEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OcorrenciaEmergenciaRepository extends JpaRepository<OcorrenciaEmergencia, Long>, OcorrenciaEmergenciaRepositoryCustom {
}
