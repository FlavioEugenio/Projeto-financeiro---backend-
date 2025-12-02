package financeiro.damo.DTO;

import financeiro.damo.Entity.Endereco;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DadosCadastroPessoa(
        @NotBlank String nome,
        @Email String email,
        Endereco endereco
) {}