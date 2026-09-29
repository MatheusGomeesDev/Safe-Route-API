package com.saferoute.api.business.pontocolaborativo;

import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.PontoColaborativoCadastroDTO;
import com.saferoute.api.dto.PontoColaborativoDTO;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.PontoColaborativo;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PontoColaborativoService {

    @Autowired
    private PontoColaborativoRepository pontoColaborativoRepository;

    @Autowired
    private PontoColaborativoEntityConverter pontoColaborativoEntityConverter;

    @Autowired
    private SecurityUtil securityUtil;

    @Transactional
    public PontoColaborativoDTO registrarPonto(PontoColaborativoCadastroDTO dto) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        try {
            PontoColaborativo entity = pontoColaborativoEntityConverter.fromCadastroDTO(dto);
            entity.setId(null);
            entity.setUsuario(usuarioLogado);
            entity.setDataRegistro(LocalDateTime.now());
            entity.setStatusAtivo(Boolean.TRUE);
            entity.setFlExclusao(Boolean.FALSE);

            entity = pontoColaborativoRepository.save(entity);
            return pontoColaborativoEntityConverter.toDTO(entity);
        } catch (IllegalArgumentException e) {
            throw new RegraNegocioException("Tipo de ponto colaborativo inválido: " + dto.getTipoPonto());
        }
    }

    public List<PontoColaborativoDTO> listarPontosAtivos(String tipoPonto) {
        List<PontoColaborativo> pontos;
        if (tipoPonto != null && !tipoPonto.isBlank()) {
            pontos = pontoColaborativoRepository.listarPontosPorTipoAtivos(tipoPonto);
        } else {
            pontos = pontoColaborativoRepository.listarPontosAtivos();
        }
        return pontoColaborativoEntityConverter.toDTOList(pontos);
    }

    // CT31
    @Transactional
    public PontoColaborativoDTO inativarPonto(Long idPonto) {
        PontoColaborativo ponto = pontoColaborativoRepository.findById(idPonto)
                .filter(p -> !p.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ponto colaborativo não encontrado"));

        ponto.setStatusAtivo(Boolean.FALSE);
        ponto = pontoColaborativoRepository.save(ponto);
        return pontoColaborativoEntityConverter.toDTO(ponto);
    }
}
