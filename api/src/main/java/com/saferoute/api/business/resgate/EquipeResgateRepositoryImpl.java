package com.saferoute.api.business.resgate;

import com.saferoute.api.model.EquipeResgate;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class EquipeResgateRepositoryImpl implements EquipeResgateRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<EquipeResgate> listarEquipesAtivas() {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select e ");
        sql.append("from EquipeResgate e ");
        sql.append("left join fetch e.usuarioLider l ");
        sql.append("where 1 = 1 ");
        sql.append(" and e.flExclusao = false ");
        sql.append("order by e.identificacaoEquipe asc ");

        TypedQuery<EquipeResgate> query = entityManager.createQuery(sql.toString(), EquipeResgate.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public Optional<EquipeResgate> buscarEquipeDoUsuario(Long idUsuario) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select e ");
        sql.append("from EquipeResgate e ");
        sql.append("left join fetch e.usuarioLider l ");
        sql.append("where 1 = 1 ");
        sql.append(" and e.flExclusao = false ");
        sql.append(" and (e.usuarioLider.id = :idUsuario ");
        sql.append("      or exists (select m from MembroEquipe m where m.equipe = e and m.usuario.id = :idUsuario and m.flExclusao = false and m.statusMembro = com.saferoute.api.enums.StatusMembroEnum.APRO)) ");
        params.put("idUsuario", idUsuario);

        TypedQuery<EquipeResgate> query = entityManager.createQuery(sql.toString(), EquipeResgate.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList().stream().findFirst();
    }
}
