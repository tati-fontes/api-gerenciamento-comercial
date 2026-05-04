package br.com.sistemagestao.api.service;
import br.com.sistemagestao.api.model.Fornecedor;
import br.com.sistemagestao.api.model.Pessoa;
import br.com.sistemagestao.api.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    PessoaRepository pessoaRepository;

    public void criarPessoa(Pessoa pessoa) {
        pessoaRepository.save(pessoa);
    }

    public List<Pessoa> listarTodasPessoas() {
        return pessoaRepository.findAll();
    }


}
