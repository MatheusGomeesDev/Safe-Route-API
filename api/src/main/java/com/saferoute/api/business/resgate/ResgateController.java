package com.saferoute.api.business.resgate;

import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaService;
import com.saferoute.api.business.setor.SetorBuscaService;
import com.saferoute.api.dto.AtualizarStatusOcorrenciaDTO;
import com.saferoute.api.dto.AtivarSetorDTO;
import com.saferoute.api.dto.EquipeResgateDTO;
import com.saferoute.api.dto.OcorrenciaDetalheDTO;
import com.saferoute.api.dto.OcorrenciaEmergenciaDTO;
import com.saferoute.api.dto.SetorBuscaDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
@RequestMapping("/api/resgate")
@PreAuthorize("hasAnyRole('RESG', 'ADMN')")
public class ResgateController {

    @Autowired
    private OcorrenciaEmergenciaService ocorrenciaEmergenciaService;

    @Autowired
    private SetorBuscaService setorBuscaService;

    @Autowired
    private EquipeResgateService equipeResgateService;

    // RF10
    @GetMapping("/ocorrencias")
    public ResponseEntity<List<OcorrenciaEmergenciaDTO>> listarOcorrenciasPainel() {
        List<OcorrenciaEmergenciaDTO> ativas = ocorrenciaEmergenciaService.listarOcorrenciasAtivas();
        return ResponseEntity.ok(ativas);
    }

    // RF10 / RF11
    @GetMapping("/ocorrencias/{idOcorrencia}")
    public ResponseEntity<OcorrenciaDetalheDTO> buscarDetalhesOcorrencia(@PathVariable Long idOcorrencia) {
        OcorrenciaDetalheDTO detalhes = ocorrenciaEmergenciaService.buscarDetalhesOcorrencia(idOcorrencia);
        return ResponseEntity.ok(detalhes);
    }

    // RF15 / RN06
    @PutMapping("/ocorrencias/{idOcorrencia}/status")
    public ResponseEntity<OcorrenciaEmergenciaDTO> atualizarStatusOcorrencia(
            @PathVariable Long idOcorrencia,
            @Valid @RequestBody AtualizarStatusOcorrenciaDTO dto) {
        OcorrenciaEmergenciaDTO atualizada = ocorrenciaEmergenciaService.atualizarStatusOcorrencia(idOcorrencia, dto);
        return ResponseEntity.ok(atualizada);
    }

    // RF12 / CT23
    @PostMapping("/ocorrencias/{idOcorrencia}/setores/ativar")
    public ResponseEntity<SetorBuscaDTO> ativarSetor(
            @PathVariable Long idOcorrencia,
            @Valid @RequestBody AtivarSetorDTO dto) {
        SetorBuscaService.ResultadoAtivacaoSetor resultado =
                setorBuscaService.ativarSetor(idOcorrencia, dto.getLinha(), dto.getColuna());
        HttpStatus status = resultado.isCriado() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(status).body(resultado.getSetor());
    }

    @GetMapping("/ocorrencias/{idOcorrencia}/setores")
    public ResponseEntity<List<SetorBuscaDTO>> listarSetoresPorOcorrencia(@PathVariable Long idOcorrencia) {
        List<SetorBuscaDTO> setores = setorBuscaService.listarSetoresPorOcorrencia(idOcorrencia);
        return ResponseEntity.ok(setores);
    }

    // RF13 / RN07 / CT24
    @PutMapping("/setores/{idSetor}/assumir")
    public ResponseEntity<SetorBuscaDTO> assumirSetor(
            @PathVariable Long idSetor,
            @RequestParam(value = "idEquipe", required = false) Long idEquipe) {
        SetorBuscaDTO setor = setorBuscaService.assumirSetor(idSetor, idEquipe);
        return ResponseEntity.ok(setor);
    }

    // RF13 / RN07 / CT24
    @PutMapping("/setores/{idSetor}/status")
    public ResponseEntity<SetorBuscaDTO> atualizarStatusSetor(
            @PathVariable Long idSetor,
            @RequestParam("status") String status) {
        SetorBuscaDTO setor = setorBuscaService.atualizarStatusSetor(idSetor, status);
        return ResponseEntity.ok(setor);
    }

    @GetMapping("/equipes")
    public ResponseEntity<List<EquipeResgateDTO>> listarEquipes() {
        List<EquipeResgateDTO> equipes = equipeResgateService.listarEquipesAtivas();
        return ResponseEntity.ok(equipes);
    }

    @GetMapping("/equipes/minha")
    public ResponseEntity<EquipeResgateDTO> buscarMinhaEquipe() {
        EquipeResgateDTO equipe = equipeResgateService.buscarMinhaEquipe();
        return ResponseEntity.ok(equipe);
    }
}
