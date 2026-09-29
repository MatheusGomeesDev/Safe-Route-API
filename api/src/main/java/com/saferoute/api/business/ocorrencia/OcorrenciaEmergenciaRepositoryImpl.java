package com.saferoute.api.business.ocorrencia;

import com.saferoute.api.enums.StatusOcorrenciaEnum;
import com.saferoute.api.model.OcorrenciaEmergencia;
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
public class OcorrenciaEmergenciaRepositoryImpl implements OcorrenciaEmergenciaRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<OcorrenciaEmergencia> listarOcorrenciasAtivas() {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select o ");
        sql.append("from OcorrenciaEmergencia o ");
        sql.append("join fetch o.atividade a ");
        sql.append("join fetch a.usuario u ");
        sql.append("left join fetch o.usuarioResponsavel r ");
        sql.append("where 1 = 1 ");
        sql.append(" and o.flExclusao = false ");
        sql.append(" and o.statusOcorrencia in (:statusAtivos) ");
        sql.append("order by o.dataHoraAcionamento desc ");
        params.put("statusAtivos", Arrays.asList(
                StatusOcorrenciaEnum.ABER,
                StatusOcorrenciaEnum.BUSC,
                StatusOcorrenciaEnum.LOCA
        ));

        TypedQuery<OcorrenciaEmergencia> query = entityManager.createQuery(sql.toString(), OcorrenciaEmergencia.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public List<OcorrenciaEmergencia> listarPorUsuarioVitima(Long idUsuario) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select o ");
        sql.append("from OcorrenciaEmergencia o ");
        sql.append("join fetch o.atividade a ");
        sql.append("where 1 = 1 ");
        sql.append(" and o.flExclusao = false ");
        sql.append(" and a.usuario.id = :idUsuario ");
        sql.append("order by o.dataHoraAcionamento desc ");
        params.put("idUsuario", idUsuario);

        TypedQuery<OcorrenciaEmergencia> query = entityManager.createQuery(sql.toString(), OcorrenciaEmergencia.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList();
    }

    @Override
    public Optional<OcorrenciaEmergencia> buscarOcorrenciaAtivaPorAtividade(Long idAtividade) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select o ");
        sql.append("from OcorrenciaEmergencia o ");
        sql.append("where 1 = 1 ");
        sql.append(" and o.flExclusao = false ");
        sql.append(" and o.atividade.id = :idAtividade ");
        sql.append(" and o.statusOcorrencia != :statusEncerrada ");
        params.put("idAtividade", idAtividade);
        params.put("statusEncerrada", StatusOcorrenciaEnum.ENCE);

        TypedQuery<OcorrenciaEmergencia> query = entityManager.createQuery(sql.toString(), OcorrenciaEmergencia.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList().stream().findFirst();
    }

    @Override
    public Optional<OcorrenciaEmergencia> buscarPorIdComDetalhes(Long idOcorrencia) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select o ");
        sql.append("from OcorrenciaEmergencia o ");
        sql.append("join fetch o.atividade a ");
        sql.append("join fetch a.usuario u ");
        sql.append("left join fetch o.usuarioResponsavel r ");
        sql.append("where 1 = 1 ");
        sql.append(" and o.flExclusao = false ");
        sql.append(" and o.id = :idOcorrencia ");
        params.put("idOcorrencia", idOcorrencia);

        TypedQuery<OcorrenciaEmergencia> query = entityManager.createQuery(sql.toString(), OcorrenciaEmergencia.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList().stream().findFirst();
    }
}
