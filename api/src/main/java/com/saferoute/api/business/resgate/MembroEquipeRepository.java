package com.saferoute.api.business.resgate;

import com.saferoute.api.model.MembroEquipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembroEquipeRepository extends JpaRepository<MembroEquipe, Long> {

    List<MembroEquipe> findByEquipeIdAndFlExclusaoFalse(Long idEquipe);
    
}
