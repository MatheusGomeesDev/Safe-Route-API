package com.saferoute.api.business.usuario;

import com.saferoute.api.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Usuario> buscarPorEmailAtivo(String emailLogin) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("select u ");
        sql.append("from Usuario u ");
        sql.append("join fetch u.perfil p ");
        sql.append("where 1 = 1 ");
        sql.append(" and u.flExclusao = false ");
        sql.append(" and u.emailLogin = :emailLogin ");
        params.put("emailLogin", emailLogin);

        TypedQuery<Usuario> query = entityManager.createQuery(sql.toString(), Usuario.class);
        params.forEach((key, value) -> query.setParameter(key, value));

        return query.getResultList().stream().findFirst();
    }
}
