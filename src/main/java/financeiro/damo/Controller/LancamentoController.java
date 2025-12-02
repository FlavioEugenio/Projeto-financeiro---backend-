package financeiro.damo.Controller;

import financeiro.damo.DTO.DadosCadastroLancamento;
import financeiro.damo.DTO.DadosListagemLancamento;
import financeiro.damo.Entity.Categoria;
import financeiro.damo.Entity.Lancamento;
import financeiro.damo.Entity.Pessoa;
import financeiro.damo.Repository.CategoriaRepository;
import financeiro.damo.Repository.LancamentoRepository;
import financeiro.damo.Repository.PessoaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lancamentos")
public class LancamentoController {

    @Autowired
    private LancamentoRepository repository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @PostMapping
    public void cadastrar(@RequestBody @Valid DadosCadastroLancamento dados) {

        Pessoa pessoa = pessoaRepository.getReferenceById(dados.pessoaId());
        Categoria categoria = categoriaRepository.getReferenceById(dados.categoriaId());

        repository.save(new Lancamento(dados, pessoa, categoria));
    }

    @GetMapping
    public Page<DadosListagemLancamento> listar(
            @PageableDefault(size = 10, sort = "descricao") Pageable paginacao) {
        return repository.findAll(paginacao).map(DadosListagemLancamento::new);
    }
}
