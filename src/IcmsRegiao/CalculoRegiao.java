package IcmsRegiao;

import Modelo.Orcamento;
import java.math.BigDecimal;

public interface CalculoRegiao {
    public BigDecimal calculoPorRegiao(Orcamento orcamento);
}
