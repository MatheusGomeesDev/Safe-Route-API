package com.saferoute.api.business.usuario;

import com.saferoute.api.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Usuario> buscarPorEmailAtivo(String emailLogin) {
        String jpql = "SELECT u FROM Usuario u JOIN FETCH u.perfil WHERE u.emailLogin = :emailLogin AND u.flExclusao = false";
        TypedQuery<Usuario> query = entityManager.createQuery(jpql, Usuario.class);
        query.setParameter("emailLogin", emailLogin);
        return query.getResultStream().findFirst();
    }
}
