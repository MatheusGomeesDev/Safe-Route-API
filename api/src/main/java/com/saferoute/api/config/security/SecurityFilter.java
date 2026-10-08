package com.saferoute.api.config.security;

import com.saferoute.api.business.usuario.UsuarioRepository;
import com.saferoute.api.model.Usuario;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private static final long CACHE_TTL_MILLIS = 30_000;

    private final ConcurrentHashMap<String, CacheEntry> cacheUsuarioPorLogin = new ConcurrentHashMap<>();

    private record CacheEntry(Usuario usuario, long expiraEm) {
    }

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String tokenJWT = recuperarToken(request);

        if (tokenJWT != null) {
            String login = tokenService.validarToken(tokenJWT);
            if (login != null) {
                Optional<Usuario> usuarioOpt = buscarUsuarioComCache(login);
                if (usuarioOpt.isPresent()) {
                    Usuario usuario = usuarioOpt.get();
                    String role = "ROLE_" + usuario.getPerfil().getNomePerfil().name();
                    var authorities = List.of(new SimpleGrantedAuthority(role));

                    var authentication = new UsernamePasswordAuthenticationToken(usuario, null, authorities);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        filterChain.doFilter(request, response);
    }

    private Optional<Usuario> buscarUsuarioComCache(String login) {
        long agora = System.currentTimeMillis();
        CacheEntry cacheado = cacheUsuarioPorLogin.get(login);
        if (cacheado != null && cacheado.expiraEm() > agora) {
            return Optional.of(cacheado.usuario());
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.buscarPorEmailAtivo(login);
        if (usuarioOpt.isPresent()) {
            cacheUsuarioPorLogin.put(login, new CacheEntry(usuarioOpt.get(), agora + CACHE_TTL_MILLIS));
        } else {
            cacheUsuarioPorLogin.remove(login);
        }
        return usuarioOpt;
    }

    private String recuperarToken(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.replace("Bearer ", "").trim();
        }
        return null;
    }
}
