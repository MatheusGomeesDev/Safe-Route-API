package com.saferoute.api.business.pontocolaborativo;

import com.saferoute.api.enums.TipoPontoColaborativoEnum;
import com.saferoute.api.model.PontoColaborativo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PontoColaborativoRepositoryImpl implements PontoColaborativoRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<PontoColaborativo> listarPontosAtivos() {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select p ");
        sql.append("from PontoColaborativo p ");
        sql.append("join fetch p.usuario u ");
        sql.append("where 1 = 1 ");
        sql.append(" and p.flExclusao = false ");
        sql.append(" and p.statusAtivo = true ");
        sql.append("order by p.dataRegistro desc ");

        TypedQuery<PontoColaborativo> query = entityManager.createQuery(sql.toString(), PontoColaborativo.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public List<PontoColaborativo> listarPontosPorTipoAtivos(String tipoPonto) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select p ");
        sql.append("from PontoColaborativo p ");
        sql.append("join fetch p.usuario u ");
        sql.append("where 1 = 1 ");
        sql.append(" and p.flExclusao = false ");
        sql.append(" and p.statusAtivo = true ");

        if (tipoPonto != null && !tipoPonto.isBlank()) {
            sql.append(" and p.tipoPonto = :tipoPonto ");
            params.put("tipoPonto", TipoPontoColaborativoEnum.valueOf(tipoPonto.toUpperCase()));
        }

        sql.append("order by p.dataRegistro desc ");

        TypedQuery<PontoColaborativo> query = entityManager.createQuery(sql.toString(), PontoColaborativo.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }
}
