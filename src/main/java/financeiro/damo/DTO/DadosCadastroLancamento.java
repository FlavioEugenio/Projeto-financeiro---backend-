package financeiro.damo.DTO;

import financeiro.damo.Entity.TipoLancamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosCadastroLancamento(
        String descricao,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        BigDecimal valor,
        String observacao,
        TipoLancamento tipo,
        Long pessoaId,
        Long categoriaId
) {}
