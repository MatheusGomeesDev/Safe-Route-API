package com.saferoute.api.business.atividade;

import com.saferoute.api.model.Atividade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtividadeRepository extends JpaRepository<Atividade, Long>, AtividadeRepositoryCustom {
}
