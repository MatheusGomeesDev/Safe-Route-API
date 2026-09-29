package com.saferoute.api.business.usuario;

import com.saferoute.api.dto.UsuarioDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/me")
    public ResponseEntity<UsuarioDTO> buscarUsuarioLogado() {
        UsuarioDTO usuario = usuarioService.buscarPerfilUsuarioLogado();
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/{idUsuario}")
    public ResponseEntity<UsuarioDTO> buscarPorId(@PathVariable Long idUsuario) {
        UsuarioDTO usuario = usuarioService.buscarPorId(idUsuario);
        return ResponseEntity.ok(usuario);
    }
}
