package com.saferoute.api.business.contato;

import com.saferoute.api.model.ContatoEmergencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ContatoEmergenciaRepositoryImpl implements ContatoEmergenciaRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<ContatoEmergencia> listarPorUsuarioAtivo(Long idUsuario) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select c ");
        sql.append("from ContatoEmergencia c ");
        sql.append("where 1 = 1 ");
        sql.append(" and c.flExclusao = false ");
        sql.append(" and c.usuario.id = :idUsuario ");
        params.put("idUsuario", idUsuario);

        TypedQuery<ContatoEmergencia> query = entityManager.createQuery(sql.toString(), ContatoEmergencia.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public long contarContatosAtivosPorUsuario(Long idUsuario) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select count(c) ");
        sql.append("from ContatoEmergencia c ");
        sql.append("where 1 = 1 ");
        sql.append(" and c.flExclusao = false ");
        sql.append(" and c.usuario.id = :idUsuario ");
        params.put("idUsuario", idUsuario);

        TypedQuery<Long> query = entityManager.createQuery(sql.toString(), Long.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        Long count = query.getSingleResult();
        return count != null ? count : 0L;
    }
}
