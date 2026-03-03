public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        // TODO:
        // - null o en blanco -> false
        // - longitud exacta 6
        return false;
    }

    public static boolean esTipoValido(int tipo) {
        // TODO: 1, 2 o 3
        return false;
    }

    public static boolean esMinutoValido(int minutos) {
        // TODO: 1..180
        return false;
    }

    public static String clasificarCarga(int minutos) {
        // TODO:
        // BAJA <= 30
        // MEDIA 31..90
        // ALTA > 90
        return "";
    }

    public static boolean debeEscalar(int tipo, int minutos) {
        // TODO: tipo Soporte (1) y minutos > 120
        return false;
    }
}
