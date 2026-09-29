package com.saferoute.api.business.ocorrencia;

import com.saferoute.api.dto.AtualizarStatusOcorrenciaDTO;
import com.saferoute.api.dto.OcorrenciaDetalheDTO;
import com.saferoute.api.dto.OcorrenciaEmergenciaCadastroDTO;
import com.saferoute.api.dto.OcorrenciaEmergenciaDTO;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ocorrencias")
public class OcorrenciaEmergenciaController {

    @Autowired
    private OcorrenciaEmergenciaService ocorrenciaEmergenciaService;

    @PostMapping("/sos")
    public ResponseEntity<OcorrenciaEmergenciaDTO> acionarSos(@Valid @RequestBody OcorrenciaEmergenciaCadastroDTO dto) {
        OcorrenciaEmergenciaDTO criada = ocorrenciaEmergenciaService.acionarEmergencia(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @GetMapping("/ativas")
    public ResponseEntity<List<OcorrenciaEmergenciaDTO>> listarAtivas() {
        List<OcorrenciaEmergenciaDTO> ativas = ocorrenciaEmergenciaService.listarOcorrenciasAtivas();
        return ResponseEntity.ok(ativas);
    }

    @GetMapping("/{idOcorrencia}/detalhes")
    public ResponseEntity<OcorrenciaDetalheDTO> buscarDetalhes(@PathVariable Long idOcorrencia) {
        OcorrenciaDetalheDTO detalhes = ocorrenciaEmergenciaService.buscarDetalhesOcorrencia(idOcorrencia);
        return ResponseEntity.ok(detalhes);
    }

    @PutMapping("/{idOcorrencia}/status")
    public ResponseEntity<OcorrenciaEmergenciaDTO> atualizarStatus(
            @PathVariable Long idOcorrencia,
            @Valid @RequestBody AtualizarStatusOcorrenciaDTO dto) {
        OcorrenciaEmergenciaDTO atualizada = ocorrenciaEmergenciaService.atualizarStatusOcorrencia(idOcorrencia, dto);
        return ResponseEntity.ok(atualizada);
    }
}
