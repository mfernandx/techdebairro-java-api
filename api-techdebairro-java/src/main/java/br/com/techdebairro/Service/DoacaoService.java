package br.com.techdebairro.Service;

import br.com.techdebairro.DTO.DoacaoDTO;
import br.com.techdebairro.Repository.DoacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.sql.SQLException;

@ApplicationScoped
public class DoacaoService {

    @Inject
    DoacaoRepository doacaoRepository;

    public void registraSolicitacaoDoacao(DoacaoDTO doacaoDTO) throws SQLException {
        validaDoacao(doacaoDTO);
        doacaoRepository.registrarDoacaoBD(doacaoDTO);
    }



    public void validaDoacao(DoacaoDTO doacaoDTO){
        if (doacaoDTO==null || doacaoDTO.getNomeDoador().isEmpty() ){
            throw new IllegalArgumentException("Nome inválido!");
        }
        if (doacaoDTO==null || doacaoDTO.getTipoDoador().isEmpty()){
            throw new IllegalArgumentException("Tipo inválido!");
        }
        if (doacaoDTO==null || doacaoDTO.getContatoDoador().isEmpty()){
            throw new IllegalArgumentException("Contato inválido!");
        }
        if (doacaoDTO==null || doacaoDTO.getEquipamento().getTipoEquipamento().isEmpty()){
            throw new IllegalArgumentException("Equipamento inválido!");
        }
        if (doacaoDTO==null || doacaoDTO.getEquipamento().getMarca().isEmpty()){
            throw new IllegalArgumentException("Marca inválida!");
        }
        if (doacaoDTO==null || doacaoDTO.getEquipamento().getModelo().isEmpty()){
            throw new IllegalArgumentException("Modelo inválido!");
        }
        if (doacaoDTO==null || doacaoDTO.getEquipamento().getDescricaoEstado().isEmpty()){
            throw new IllegalArgumentException("Comentário inválido!");
        }
    }
}
