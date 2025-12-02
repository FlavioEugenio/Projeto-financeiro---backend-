package financeiro.damo.Controller;

import financeiro.damo.DTO.DadosAtualizacaoPessoa;
import financeiro.damo.DTO.DadosCadastroPessoa;
import financeiro.damo.DTO.DadosListagemPessoa;
import financeiro.damo.Entity.Pessoa;
import financeiro.damo.Repository.PessoaRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaRepository repository;

    @PostMapping
    public void cadastrar(@RequestBody @Valid DadosCadastroPessoa dados){
        repository.save(new Pessoa(dados));
    }

    @GetMapping
    public Page<DadosListagemPessoa> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable paginacao){

        return repository.findAll(paginacao)
                .map(DadosListagemPessoa::new);
    }

    @PutMapping
    public void atualizar(@RequestBody @Valid DadosAtualizacaoPessoa dados){
        Pessoa pessoa = repository.getReferenceById(dados.id());
        pessoa.atualizar(dados);
        repository.save(pessoa);
    }

    @DeleteMapping("/{id}")    /// Indica que responde requisições DELETE (excluir).
    public void excluir(@PathVariable Long id){
        Pessoa pessoa = repository.getReferenceById(id);
        pessoa.excluir();
        repository.save(pessoa);
    }
}
