package com.saferoute.api.config.security;

import com.saferoute.api.business.resgate.MembroEquipeRepository;
import com.saferoute.api.enums.StatusMembroEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    @Autowired
    private MembroEquipeRepository membroEquipeRepository;

    public Usuario getUsuarioLogado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || !(authentication.getPrincipal() instanceof Usuario)) {
            throw new NaoAutorizadoException("Usuário não autenticado");
        }
        return (Usuario) authentication.getPrincipal();
    }

    public Long getIdUsuarioLogado() {
        return getUsuarioLogado().getId();
    }

    public boolean isEquipeResgateOuAdmin() {
        Usuario usuario = getUsuarioLogado();
        return usuario.getPerfil() != null &&
                (usuario.getPerfil().getNomePerfil().name().equals("RESG") ||
                 usuario.getPerfil().getNomePerfil().name().equals("ADMN"));
    }

    public boolean isAdmin() {
        Usuario usuario = getUsuarioLogado();
        return usuario.getPerfil() != null && usuario.getPerfil().getNomePerfil().name().equals("ADMN");
    }

    public boolean isMembroAprovadoDeAlgumaEquipe() {
        return membroEquipeRepository.existsByUsuarioIdAndStatusMembroAndFlExclusaoFalse(getIdUsuarioLogado(), StatusMembroEnum.APRO);
    }

   public boolean podeAtuarNaBusca() {
        return isEquipeResgateOuAdmin() || isMembroAprovadoDeAlgumaEquipe();
    }
}
