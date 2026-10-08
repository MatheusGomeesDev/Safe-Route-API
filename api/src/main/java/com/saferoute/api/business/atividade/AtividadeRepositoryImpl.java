package com.saferoute.api.business.atividade;

import com.saferoute.api.enums.StatusAtividadeEnum;
import com.saferoute.api.model.Atividade;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AtividadeRepositoryImpl implements AtividadeRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Atividade> listarHistoricoPorUsuario(Long idUsuario) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select a ");
        sql.append("from Atividade a ");
        sql.append("join fetch a.usuario u ");
        sql.append("where 1 = 1 ");
        sql.append(" and a.flExclusao = false ");
        sql.append(" and a.usuario.id = :idUsuario ");
        sql.append("order by a.horarioInicio desc ");
        params.put("idUsuario", idUsuario);

        TypedQuery<Atividade> query = entityManager.createQuery(sql.toString(), Atividade.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public Optional<Atividade> buscarAtividadeAtivaPorUsuario(Long idUsuario) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select a ");
        sql.append("from Atividade a ");
        sql.append("join fetch a.usuario u ");
        sql.append("where 1 = 1 ");
        sql.append(" and a.flExclusao = false ");
        sql.append(" and a.usuario.id = :idUsuario ");
        sql.append(" and a.statusAtividade in (:statusAtivos) ");
        sql.append("order by a.id desc ");
        params.put("idUsuario", idUsuario);
        params.put("statusAtivos", Arrays.asList(StatusAtividadeEnum.PREP, StatusAtividadeEnum.INCD));

        TypedQuery<Atividade> query = entityManager.createQuery(sql.toString(), Atividade.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList().stream().findFirst();
    }

    @Override
    public List<Atividade> listarFinalizadasPorTrilhaRegiao(String trilhaRegiao) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select a ");
        sql.append("from Atividade a ");
        sql.append("join fetch a.usuario u ");
        sql.append("where 1 = 1 ");
        sql.append(" and a.flExclusao = false ");
        sql.append(" and lower(a.trilhaRegiao) = lower(:trilhaRegiao) ");
        sql.append(" and a.statusAtividade = :statusFinalizada ");
        params.put("trilhaRegiao", trilhaRegiao);
        params.put("statusFinalizada", StatusAtividadeEnum.FINA);

        TypedQuery<Atividade> query = entityManager.createQuery(sql.toString(), Atividade.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }
}
