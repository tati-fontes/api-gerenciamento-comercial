package br.com.sistemagestao.api.mapper;

import br.com.sistemagestao.api.dto.endereco.EnderecoDTO;
import br.com.sistemagestao.api.model.Endereco;

public class EnderecoMapper {

    public static Endereco toEntity(EnderecoDTO dto){

        Endereco endereco = new Endereco();

        endereco.setCep(dto.cep());
        endereco.setLogradouro(dto.logradouro());
        endereco.setNumero(dto.numero());
        endereco.setComplemento(dto.complemento());
        endereco.setBairro(dto.bairro());
        endereco.setCidade(dto.cidade());
        endereco.setUf(dto.uf());

        return endereco;

    }

    public static EnderecoDTO toResponseDTO(Endereco endereco ) {

        return new EnderecoDTO(
                endereco.getId(),
                endereco.getCep(),
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getUf()
        );

    }
}
