package com.saferoute.api.business.resgate;

import com.saferoute.api.enums.StatusMembroEnum;
import com.saferoute.api.model.MembroEquipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MembroEquipeRepository extends JpaRepository<MembroEquipe, Long> {

    List<MembroEquipe> findByEquipeIdAndFlExclusaoFalse(Long idEquipe);

    List<MembroEquipe> findByEquipeIdAndStatusMembroAndFlExclusaoFalse(Long idEquipe, StatusMembroEnum statusMembro);

    Optional<MembroEquipe> findByEquipeIdAndUsuarioIdAndFlExclusaoFalse(Long idEquipe, Long idUsuario);

    boolean existsByUsuarioIdAndStatusMembroAndFlExclusaoFalse(Long idUsuario, StatusMembroEnum statusMembro);

}
