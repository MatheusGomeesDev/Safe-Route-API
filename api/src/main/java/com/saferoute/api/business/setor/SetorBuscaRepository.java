package com.saferoute.api.business.setor;

import com.saferoute.api.model.SetorBusca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SetorBuscaRepository extends JpaRepository<SetorBusca, Long>, SetorBuscaRepositoryCustom {
}
