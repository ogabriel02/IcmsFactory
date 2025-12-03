package IcmsRegiao;

import Modelo.Orcamento;
import java.math.BigDecimal;

public class IcmsSP implements CalculoRegiao {

    private static final BigDecimal ALIQUOTA = new BigDecimal("0.14");

    @Override
    public BigDecimal calculoPorRegiao(Orcamento orcamento) {
        // Aplica a alíquota de 14% sobre o valor do orçamento.
        return orcamento.getValorOrcamento().multiply(ALIQUOTA);
    }
}
