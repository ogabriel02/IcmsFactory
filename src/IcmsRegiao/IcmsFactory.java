package IcmsRegiao;

public class IcmsFactory {

    public CalculoRegiao getIcmsPorEstado(String nomeEstado) {
        if (nomeEstado.equalsIgnoreCase("ICMS_MG")) {
            return new IcmsMG();
        } else if (nomeEstado.equalsIgnoreCase("ICMS_SP")) {
            return new IcmsSP();
        } else if (nomeEstado.equalsIgnoreCase("ICMS_RJ")) {
            return new IcmsRJ();
        } else {
            return null;
        }
    }
}
