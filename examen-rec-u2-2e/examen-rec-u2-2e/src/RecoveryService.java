public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        if (folio == null || folio.trim().isEmpty()) {
            return false;
        }
        return folio.length() == 6;
    }

    public static boolean esTipoValido(int tipo) {
        return tipo == 1 || tipo == 2 || tipo == 3;
    }

    public static boolean esMinutoValido(int minutos) {
        return minutos >= 1 && minutos <= 180;
    }

    public static String clasificarCarga(int minutos) {
        if (minutos <= 30) {
            return "BAJA";
        } else if (minutos <= 90) {
            return "MEDIA";
        } else {
            return "ALTA";
        }
    }

    public static boolean debeEscalar(int tipo, int minutos) {
        if (tipo == 1 && minutos > 120) {
            return true;
        }
        return false;
    }
}
