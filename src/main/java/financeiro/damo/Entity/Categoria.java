package financeiro.damo.Entity;

import financeiro.damo.DTO.DadosCadastroCategoria;
import jakarta.persistence.*;
import lombok.*;

@Table(name = "categorias")
@Entity(name = "Categoria")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    public Categoria(DadosCadastroCategoria dados) {
        this.nome = dados.nome();
    }
}
