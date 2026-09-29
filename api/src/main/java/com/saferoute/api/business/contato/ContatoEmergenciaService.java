package com.saferoute.api.business.contato;

import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.ContatoEmergenciaDTO;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.ContatoEmergencia;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContatoEmergenciaService {

    private static final int LIMITE_MAXIMO_CONTATOS = 3;

    @Autowired
    private ContatoEmergenciaRepository contatoEmergenciaRepository;

    @Autowired
    private ContatoEmergenciaEntityConverter contatoEmergenciaEntityConverter;

    @Autowired
    private SecurityUtil securityUtil;

    public List<ContatoEmergenciaDTO> listarContatosUsuarioLogado() {
        Long idUsuario = securityUtil.getIdUsuarioLogado();
        List<ContatoEmergencia> contatos = contatoEmergenciaRepository.listarPorUsuarioAtivo(idUsuario);
        return contatoEmergenciaEntityConverter.toDTOList(contatos);
    }

    public List<ContatoEmergenciaDTO> listarContatosPorUsuario(Long idUsuario) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        if (!usuarioLogado.getId().equals(idUsuario) && !securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Sem permissão para consultar contatos deste usuário");
        }
        List<ContatoEmergencia> contatos = contatoEmergenciaRepository.listarPorUsuarioAtivo(idUsuario);
        return contatoEmergenciaEntityConverter.toDTOList(contatos);
    }

    @Transactional
    public ContatoEmergenciaDTO cadastrarContato(ContatoEmergenciaDTO dto) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        long totalContatos = contatoEmergenciaRepository.contarContatosAtivosPorUsuario(usuarioLogado.getId());
        if (totalContatos >= LIMITE_MAXIMO_CONTATOS) {
            throw new RegraNegocioException("Você já atingiu o limite máximo de " + LIMITE_MAXIMO_CONTATOS + " contatos de emergência cadastrados.");
        }

        ContatoEmergencia entity = contatoEmergenciaEntityConverter.toEntity(dto);
        entity.setId(null);
        entity.setUsuario(usuarioLogado);
        entity.setFlExclusao(Boolean.FALSE);

        entity = contatoEmergenciaRepository.save(entity);
        return contatoEmergenciaEntityConverter.toDTO(entity);
    }

    @Transactional
    public void removerContato(Long idContato) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        ContatoEmergencia contato = contatoEmergenciaRepository.findById(idContato)
                .filter(c -> !c.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Contato de emergência não encontrado"));

        if (!contato.getUsuario().getId().equals(usuarioLogado.getId())) {
            throw new NaoAutorizadoException("Você só pode excluir seus próprios contatos");
        }

        contato.setFlExclusao(Boolean.TRUE);
        contatoEmergenciaRepository.save(contato);
    }
}
