package financeiro.damo.Entity;

import financeiro.damo.DTO.DadosAtualizacaoPessoa;
import financeiro.damo.DTO.DadosCadastroPessoa;
import jakarta.persistence.*;
import lombok.*;

@Table(name = "pessoas")
@Entity(name = "Pessoa")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private Boolean ativo;

    @Embedded
    private Endereco endereco;

    public Pessoa(DadosCadastroPessoa dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.ativo = true;
        this.endereco = dados.endereco();
    }

    public void atualizar(DadosAtualizacaoPessoa dados){
        if (dados.nome() != null){
            this.nome = dados.nome();
        }
        if (dados.email() != null){
            this.email = dados.email();
        }
        if (dados.endereco() != null){
            this.endereco = dados.endereco();
        }
    }

    public void excluir() {
        this.ativo = false;
    }
}
