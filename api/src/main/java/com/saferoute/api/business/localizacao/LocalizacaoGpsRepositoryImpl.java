package com.saferoute.api.business.localizacao;

import com.saferoute.api.model.LocalizacaoGps;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class LocalizacaoGpsRepositoryImpl implements LocalizacaoGpsRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<LocalizacaoGps> listarPorAtividade(Long idAtividade) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select l ");
        sql.append("from LocalizacaoGps l ");
        sql.append("where 1 = 1 ");
        sql.append(" and l.flExclusao = false ");
        sql.append(" and l.atividade.id = :idAtividade ");
        sql.append("order by l.dataHoraRegistro asc ");
        params.put("idAtividade", idAtividade);

        TypedQuery<LocalizacaoGps> query = entityManager.createQuery(sql.toString(), LocalizacaoGps.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public Optional<LocalizacaoGps> buscarUltimaLocalizacaoPorAtividade(Long idAtividade) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select l ");
        sql.append("from LocalizacaoGps l ");
        sql.append("where 1 = 1 ");
        sql.append(" and l.flExclusao = false ");
        sql.append(" and l.atividade.id = :idAtividade ");
        sql.append("order by l.dataHoraRegistro desc ");
        params.put("idAtividade", idAtividade);

        TypedQuery<LocalizacaoGps> query = entityManager.createQuery(sql.toString(), LocalizacaoGps.class);
        params.forEach((key, value) -> query.setParameter(key, value));
        query.setMaxResults(1);

        return query.getResultList().stream().findFirst();
    }
}
