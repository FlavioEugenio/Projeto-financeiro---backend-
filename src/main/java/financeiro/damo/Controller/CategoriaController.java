package financeiro.damo.Controller;

import financeiro.damo.DTO.DadosCadastroCategoria;
import financeiro.damo.DTO.DadosListagemCategoria;
import financeiro.damo.Entity.Categoria;
import financeiro.damo.Entity.Pessoa;
import financeiro.damo.Repository.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository repository;

    @PostMapping
    public void cadastrar(@RequestBody @Valid DadosCadastroCategoria dados){
        repository.save(new Categoria(dados));
    }

    @GetMapping
    public Page<DadosListagemCategoria> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable paginacao){
        return repository.findAll(paginacao).map(DadosListagemCategoria::new);
    }

}

