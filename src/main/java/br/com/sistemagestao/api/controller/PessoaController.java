package br.com.sistemagestao.api.controller;
import br.com.sistemagestao.api.model.Pessoa;
import br.com.sistemagestao.api.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pessoas") // mapear - quando acessar http://api.sistema.com/pessoa, vai cair exatamente aqui(endpoint)
public class PessoaController {

    @Autowired
    PessoaService pessoaService;

    //criar - post
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarPessoa(@RequestBody Pessoa pessoa) {
        pessoaService.criarPessoa(pessoa);
    }//convertendo fornecedor JSON para fornecedor JAVA


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Pessoa> listarTodasPessoas() {
        return pessoaService.listarTodasPessoas();
    }

}
