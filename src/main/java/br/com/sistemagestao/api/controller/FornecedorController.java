package br.com.sistemagestao.api.controller;
import br.com.sistemagestao.api.model.Fornecedor;
import br.com.sistemagestao.api.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

//controler com arquitetura Rest
//acesssar um recurso (resource) especifico - Fornecedor

@RestController
@RequestMapping("/fornecedores") // mapear - quando acessar http://api.sistema.com/fornecedores, vai cair exatamente aqui(endpoint)
public class FornecedorController {

    @Autowired
    FornecedorService fornecedorService;

    //criar - post
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarFornecedor(@RequestBody Fornecedor fornecedor) {
        fornecedorService.criarFornecedor(fornecedor);
    }//convertendo fornecedor JSON para fornecedor JAVA

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Fornecedor> listarTodosFornecedores() {
        return fornecedorService.listarTodosFornecedores();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Optional<Fornecedor> buscarFornecedorPorId(@PathVariable Long id) {
        return fornecedorService.buscarFornecedorPorId(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarFornecedorPorId(@PathVariable Long id) {
        fornecedorService.deletarFornecedorPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizarFornecedorPorId(@PathVariable Long id, @RequestBody Fornecedor fornecedorAtualizadoNoFront) {
        atualizarFornecedorPorId(id, fornecedorAtualizadoNoFront);

    }

}
