package com.saferoute.api.business.resgate;

import com.saferoute.api.model.EquipeResgate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipeResgateRepository extends JpaRepository<EquipeResgate, Long>, EquipeResgateRepositoryCustom {
}
