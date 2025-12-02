package financeiro.damo.DTO;


import financeiro.damo.Entity.Pessoa;

public record DadosListagemPessoa(
        Long id,
        String nome,
        String email) {
    public DadosListagemPessoa(Pessoa pessoa) {
        this(pessoa.getId(), pessoa.getNome(), pessoa.getEmail());
    }
}