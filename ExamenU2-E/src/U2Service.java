public class U2Service {
    public static boolean esRangoValido(double t) {
        // Rango: -20 a 60
        return t >= -20 && t <= 60;
    }

    public static boolean esCritica(double t) {
        return t >= 50;
    }

    public static String clasificar(double t) {
        if (t < 10) {
            return "BAJA";
        } else if (t <= 35) {
            return "NORMAL";
        } else {
            return "ALTA";
        }
    }
}
