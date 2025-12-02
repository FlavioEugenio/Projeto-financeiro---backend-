package financeiro.damo.DTO;

import financeiro.damo.Entity.Lancamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosListagemLancamento(
        Long id,
        String descricao,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        BigDecimal valor,
        String categoria,
        String pessoa,
        String tipo
) {
    public DadosListagemLancamento(Lancamento l) {
        this(
                l.getId(),
                l.getDescricao(),
                l.getDataVencimento(),
                l.getDataPagamento(),
                l.getValor(),
                l.getCategoria().getNome(),
                l.getPessoa().getNome(),
                l.getTipo().name()
        );
    }
}
