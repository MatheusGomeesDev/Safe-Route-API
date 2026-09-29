package com.saferoute.api.business.setor;

import com.saferoute.api.model.SetorBusca;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class SetorBuscaRepositoryImpl implements SetorBuscaRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<SetorBusca> listarPorOcorrencia(Long idOcorrencia) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select s ");
        sql.append("from SetorBusca s ");
        sql.append("left join fetch s.equipe e ");
        sql.append("where 1 = 1 ");
        sql.append(" and s.flExclusao = false ");
        sql.append(" and s.ocorrencia.id = :idOcorrencia ");
        sql.append("order by s.codigoBloco asc ");
        params.put("idOcorrencia", idOcorrencia);

        TypedQuery<SetorBusca> query = entityManager.createQuery(sql.toString(), SetorBusca.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public List<SetorBusca> listarPorEquipe(Long idEquipe) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select s ");
        sql.append("from SetorBusca s ");
        sql.append("where 1 = 1 ");
        sql.append(" and s.flExclusao = false ");
        sql.append(" and s.equipe.id = :idEquipe ");
        sql.append("order by s.codigoBloco asc ");
        params.put("idEquipe", idEquipe);

        TypedQuery<SetorBusca> query = entityManager.createQuery(sql.toString(), SetorBusca.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }
}
