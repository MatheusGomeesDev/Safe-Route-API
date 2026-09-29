package com.saferoute.api.business.pontocolaborativo;

import com.saferoute.api.model.PontoColaborativo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PontoColaborativoRepository extends JpaRepository<PontoColaborativo, Long>, PontoColaborativoRepositoryCustom {
}
