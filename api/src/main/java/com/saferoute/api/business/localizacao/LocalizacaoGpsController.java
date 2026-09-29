package com.saferoute.api.business.localizacao;

import com.saferoute.api.dto.LocalizacaoGpsDTO;
import com.saferoute.api.dto.LocalizacaoLoteDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/localizacoes")
public class LocalizacaoGpsController {

    @Autowired
    private LocalizacaoGpsService localizacaoGpsService;

    @PostMapping
    public ResponseEntity<LocalizacaoGpsDTO> registrarPonto(@Valid @RequestBody LocalizacaoGpsDTO dto) {
        LocalizacaoGpsDTO criado = localizacaoGpsService.registrarLocalizacao(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PostMapping("/lote")
    public ResponseEntity<List<LocalizacaoGpsDTO>> registrarLote(@Valid @RequestBody LocalizacaoLoteDTO loteDTO) {
        List<LocalizacaoGpsDTO> criados = localizacaoGpsService.registrarLote(loteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(criados);
    }

    @GetMapping("/atividade/{idAtividade}")
    public ResponseEntity<List<LocalizacaoGpsDTO>> listarPorAtividade(@PathVariable Long idAtividade) {
        List<LocalizacaoGpsDTO> lista = localizacaoGpsService.listarPorAtividade(idAtividade);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/atividade/{idAtividade}/ultima")
    public ResponseEntity<LocalizacaoGpsDTO> buscarUltimaLocalizacao(@PathVariable Long idAtividade) {
        LocalizacaoGpsDTO ultima = localizacaoGpsService.buscarUltimaLocalizacaoPorAtividade(idAtividade);
        return ResponseEntity.ok(ultima);
    }
}
