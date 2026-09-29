package com.saferoute.api.business.atividade;

import com.saferoute.api.dto.AtividadeCadastroDTO;
import com.saferoute.api.dto.AtividadeDTO;
import com.saferoute.api.dto.TempoMedioTrilhaDTO;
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
@RequestMapping("/api/atividades")
public class AtividadeController {

    @Autowired
    private AtividadeService atividadeService;

    @PostMapping("/preparar")
    public ResponseEntity<AtividadeDTO> prepararAtividade(@Valid @RequestBody AtividadeCadastroDTO dto) {
        AtividadeDTO atividade = atividadeService.prepararAtividade(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(atividade);
    }

    @PutMapping("/{idAtividade}/iniciar")
    public ResponseEntity<AtividadeDTO> iniciarAtividade(@PathVariable Long idAtividade) {
        AtividadeDTO atividade = atividadeService.iniciarAtividade(idAtividade);
        return ResponseEntity.ok(atividade);
    }

    @PutMapping("/{idAtividade}/finalizar")
    public ResponseEntity<AtividadeDTO> finalizarAtividade(@PathVariable Long idAtividade) {
        AtividadeDTO atividade = atividadeService.finalizarAtividade(idAtividade);
        return ResponseEntity.ok(atividade);
    }

    @GetMapping("/historico")
    public ResponseEntity<List<AtividadeDTO>> listarHistorico() {
        List<AtividadeDTO> historico = atividadeService.listarHistoricoUsuarioLogado();
        return ResponseEntity.ok(historico);
    }

    @GetMapping("/ativa")
    public ResponseEntity<AtividadeDTO> buscarAtividadeAtiva() {
        AtividadeDTO ativa = atividadeService.buscarAtividadeAtivaUsuarioLogado();
        if (ativa == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(ativa);
    }

    @GetMapping("/{idAtividade}")
    public ResponseEntity<AtividadeDTO> buscarPorId(@PathVariable Long idAtividade) {
        AtividadeDTO atividade = atividadeService.buscarPorId(idAtividade);
        return ResponseEntity.ok(atividade);
    }

    @GetMapping("/tempo-medio")
    public ResponseEntity<TempoMedioTrilhaDTO> consultarTempoMedio(@RequestParam("trilha") String trilha) {
        TempoMedioTrilhaDTO resultado = atividadeService.consultarTempoMedioHistorico(trilha);
        return ResponseEntity.ok(resultado);
    }
}
