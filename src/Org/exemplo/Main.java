package Org.exemplo;

import IcmsRegiao.CalculoRegiao;
import IcmsRegiao.IcmsFactory;
import Modelo.Orcamento;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Orcamento orcamentoMG = new Orcamento(new BigDecimal("1000.00"), "ICMS_MG");
        Orcamento orcamentoSP = new Orcamento(new BigDecimal("1000.00"), "ICMS_SP");
        Orcamento orcamentoRJ = new Orcamento(new BigDecimal("1000.00"), "ICMS_RJ");

        IcmsFactory icmsFactory = new IcmsFactory();

        CalculoRegiao calculoMG = icmsFactory.getIcmsPorEstado(orcamentoMG.getIcmsRegiao());
        BigDecimal resultadoMG = calculoMG.calculoPorRegiao(orcamentoMG);

        CalculoRegiao calculoSP = icmsFactory.getIcmsPorEstado(orcamentoSP.getIcmsRegiao());
        BigDecimal resultadoSP = calculoSP.calculoPorRegiao(orcamentoSP);

        CalculoRegiao calculoRJ = icmsFactory.getIcmsPorEstado(orcamentoRJ.getIcmsRegiao());
        BigDecimal resultadoRJ = calculoRJ.calculoPorRegiao(orcamentoRJ);

        System.out.println("--- Demonstração do Padrão Factory Method (ICMS) ---");
        System.out.println("Valor do Orçamento Base: R$ " + orcamentoMG.getValorOrcamento());
        System.out.println("-----------------------------------------------------");

        System.out.println("ICMS para " + orcamentoMG.getIcmsRegiao() + " (10%): R$ " + resultadoMG);
        System.out.println("ICMS para " + orcamentoSP.getIcmsRegiao() + " (14%): R$ " + resultadoSP);
        System.out.println("ICMS para " + orcamentoRJ.getIcmsRegiao() + " (17%): R$ " + resultadoRJ);

        Orcamento orcamentoES = new Orcamento(new BigDecimal("1000.00"), "ICMS_ES");
        CalculoRegiao calculoES = icmsFactory.getIcmsPorEstado(orcamentoES.getIcmsRegiao());
        if (calculoES == null) {
            System.out.println("-----------------------------------------------------");
            System.out.println("ICMS para " + orcamentoES.getIcmsRegiao() + ": Região não mapeada na Factory. Retornou null.");
        }
    }
}
