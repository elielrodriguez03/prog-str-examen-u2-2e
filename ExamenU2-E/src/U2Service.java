public class U2Service {
    public static boolean esRangoValido(double temperatura) {
        // TODO: -20..60
        if (temperatura >= (-20) && temperatura <= 60){
            return true;
        }
        return false;
    }
    public static boolean esCritica(double temperatura) {
        // TODO: >=50
        if (temperatura >=50){
            return true;
        }
        return false;
    }
    public static String clasificar(double temperatura,int bajas, int normales, int altas) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        String c;
        if (temperatura <10){
            return "BAJA";
        } else if (temperatura >= 10 && temperatura <= 35) {
            return "NORMAL";
        } else if (temperatura >35) {
            return "ALTA";
        }
        return "";
    }
}
