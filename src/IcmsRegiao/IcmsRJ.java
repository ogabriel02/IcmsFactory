package IcmsRegiao;

import Modelo.Orcamento;
import java.math.BigDecimal;

public class IcmsRJ implements CalculoRegiao {

    private static final BigDecimal ALIQUOTA = new BigDecimal("0.17");

    @Override
    public BigDecimal calculoPorRegiao(Orcamento orcamento) {
        return orcamento.getValorOrcamento().multiply(ALIQUOTA);
    }
}
