package com.saferoute.api.business.resgate;

import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaService;
import com.saferoute.api.dto.CriarEquipeDTO;
import com.saferoute.api.dto.EquipeResgateDTO;
import com.saferoute.api.dto.OcorrenciaEmergenciaDTO;
import com.saferoute.api.dto.SolicitacaoMembroDTO;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/grupos")
public class GrupoController {

    @Autowired
    private OcorrenciaEmergenciaService ocorrenciaEmergenciaService;

    @Autowired
    private EquipeResgateService equipeResgateService;

    // RN03 / RNF01: a lista expõe nome e localização da vítima, então só é entregue
    // a Equipe de Resgate ou Administrador (os demais perfis recebem 403).
    @GetMapping("/ocorrencias")
    public ResponseEntity<List<OcorrenciaEmergenciaDTO>> listarOcorrencias() {
        return ResponseEntity.ok(ocorrenciaEmergenciaService.listarOcorrenciasAtivas());
    }

    @GetMapping("/equipes")
    public ResponseEntity<List<EquipeResgateDTO>> listarEquipes() {
        return ResponseEntity.ok(equipeResgateService.listarEquipesAtivas());
    }

    @GetMapping("/equipes/minha")
    public ResponseEntity<EquipeResgateDTO> buscarMinhaEquipe() {
        return ResponseEntity.ok(equipeResgateService.buscarMinhaEquipe());
    }

    @PostMapping("/equipes")
    @PreAuthorize("hasAnyRole('RESG', 'ADMN')")
    public ResponseEntity<EquipeResgateDTO> criarEquipe(@Valid @RequestBody CriarEquipeDTO dto) {
        EquipeResgateDTO criada = equipeResgateService.criarEquipe(dto.getIdentificacaoEquipe());
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PostMapping("/equipes/{idEquipe}/solicitar")
    public ResponseEntity<SolicitacaoMembroDTO> solicitarEntrada(@PathVariable Long idEquipe) {
        SolicitacaoMembroDTO solicitacao = equipeResgateService.solicitarEntrada(idEquipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitacao);
    }

    @GetMapping("/equipes/{idEquipe}/solicitacoes")
    public ResponseEntity<List<SolicitacaoMembroDTO>> listarSolicitacoesPendentes(@PathVariable Long idEquipe) {
        return ResponseEntity.ok(equipeResgateService.listarSolicitacoesPendentes(idEquipe));
    }

    @PutMapping("/solicitacoes/{idMembro}/aprovar")
    public ResponseEntity<SolicitacaoMembroDTO> aprovarSolicitacao(@PathVariable Long idMembro) {
        return ResponseEntity.ok(equipeResgateService.aprovarSolicitacao(idMembro));
    }

    @PutMapping("/solicitacoes/{idMembro}/recusar")
    public ResponseEntity<SolicitacaoMembroDTO> recusarSolicitacao(@PathVariable Long idMembro) {
        return ResponseEntity.ok(equipeResgateService.recusarSolicitacao(idMembro));
    }
}
