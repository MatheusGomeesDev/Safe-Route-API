package com.saferoute.api.business.pontocolaborativo;

import com.saferoute.api.dto.PontoColaborativoCadastroDTO;
import com.saferoute.api.dto.PontoColaborativoDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pontos")
public class PontoColaborativoController {

    @Autowired
    private PontoColaborativoService pontoColaborativoService;

    @PostMapping
    public ResponseEntity<PontoColaborativoDTO> cadastrarPonto(@Valid @RequestBody PontoColaborativoCadastroDTO dto) {
        PontoColaborativoDTO criado = pontoColaborativoService.registrarPonto(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<PontoColaborativoDTO>> listarPontos(@RequestParam(value = "tipo", required = false) String tipo) {
        List<PontoColaborativoDTO> lista = pontoColaborativoService.listarPontosAtivos(tipo);
        return ResponseEntity.ok(lista);
    }

    @PutMapping("/{idPonto}/inativar")
    public ResponseEntity<PontoColaborativoDTO> inativarPonto(@PathVariable Long idPonto) {
        PontoColaborativoDTO atualizado = pontoColaborativoService.inativarPonto(idPonto);
        return ResponseEntity.ok(atualizado);
    }
}
