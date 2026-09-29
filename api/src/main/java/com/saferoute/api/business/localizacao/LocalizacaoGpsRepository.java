package com.saferoute.api.business.localizacao;

import com.saferoute.api.model.LocalizacaoGps;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalizacaoGpsRepository extends JpaRepository<LocalizacaoGps, Long>, LocalizacaoGpsRepositoryCustom {
}
