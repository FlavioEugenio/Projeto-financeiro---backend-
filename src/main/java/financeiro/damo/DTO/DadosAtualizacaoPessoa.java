package financeiro.damo.DTO;

import financeiro.damo.Entity.Endereco;
import jakarta.validation.constraints.Email;

public record DadosAtualizacaoPessoa(
        Long id,
        String nome,
        @Email String email,
        Endereco endereco
) {}