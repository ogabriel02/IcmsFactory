package IcmsRegiao;

import Modelo.Orcamento;
import java.math.BigDecimal;

public class IcmsMG implements CalculoRegiao {

    private static final BigDecimal ALIQUOTA = new BigDecimal("0.10");

    @Override
    public BigDecimal calculoPorRegiao(Orcamento orcamento) {
        // Aplica a alíquota de 10% sobre o valor do orçamento.
        return orcamento.getValorOrcamento().multiply(ALIQUOTA);
    }
}
