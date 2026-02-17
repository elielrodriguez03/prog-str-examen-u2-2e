public class U2Service {

    public static boolean esRangoValido(double t) {
        // -20..60 (incluye ambos extremos)
        return t >= -20 && t <= 60;
    }

    public static boolean esCritica(double t) {
        // >= 50
        return t >= 50;
    }

    public static String clasificar(double t) {
        // BAJA (<10), NORMAL (10..35), ALTA (>35)
        if (t < 10) {
            return "BAJA";
        } else if (t <= 35) {
            return "NORMAL";
        } else {
            return "ALTA";
        }
    }
}