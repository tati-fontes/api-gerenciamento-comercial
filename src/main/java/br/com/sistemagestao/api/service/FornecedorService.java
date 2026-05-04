package br.com.sistemagestao.api.service;

import br.com.sistemagestao.api.model.Fornecedor;
import br.com.sistemagestao.api.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

//aqui em fornecedor nao tem boas praticas de mercado - melhor didatica.
//em cliente e produto sim , sera para o mercado

//primeira regra sera criar um fornecedor e levarao BD
// injecao de dependencia pra ter acesso ao BD com autowired
// injeta repository no service

@Service
public class FornecedorService {

    // injecao do repository no service
    // utilizar o que o repository pode fazer aqui no service

    @Autowired
    FornecedorRepository fornecedorRepository;//nome da injecao fonecedroRepository

    //primeira regra criar
    public void criarFornecedor(Fornecedor fornecedor) {
        fornecedorRepository.save(fornecedor);
    }

    public List<Fornecedor> listarTodosFornecedores() {
        return fornecedorRepository.findAll();
    }

    public Optional<Fornecedor> buscarFornecedorPorId(Long id) {
        return fornecedorRepository.findById(id);
    }

    public void deletarFornecedorPorId(Long id) {
       fornecedorRepository.deleteById(id);
    }

    public void atualizarFornecedorPorId(Long id, Fornecedor fornecedorAtualizadoNoFront) {
        // 1 - pegar o que existe
        // 2 - validar se o que pegou existe realmente no BD
        // 3 -  sobreescrever com a atualizaçao
        // 2 -  devolver atualizado

        // 1 - pegar o que existe:
       Optional<Fornecedor> fornecedor = buscarFornecedorPorId(id);

        // 2 - validar se o que pegou existe realmente no BD
        if (fornecedor.isEmpty()) {
            throw new ResponseStatusException(//lancou nova exception
                    HttpStatus.NOT_FOUND,
                    "Fornecedor não encontrado no BD"
            );
        }

        //se nao entrou no if entao existe, prosseguir com atualizaçao

        // 3 -  sobreescrever com a atualizaçao
        Fornecedor fornecedorAtualizado = fornecedor.get();

        fornecedorAtualizado.setNomeFantasia(fornecedorAtualizadoNoFront.getNomeFantasia());
        fornecedorAtualizado.setEmail(fornecedorAtualizadoNoFront.getEmail());
        //set no que existe , get no que vem do front
    }

}
