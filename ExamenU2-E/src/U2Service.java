public class U2Service {
    /*
    * Metodo que calcula si la temperatura se encuentra en un rango valido
    * @temperatura -> El valor enviado desde Main.java hasta aqui
    * @return -> false si la temperatura esta fuera del rango
     */
    public static boolean esRangoValido(double temperatura) {
        // TODO: -20..60
        if (temperatura < -20 || temperatura > 60){
            return false;
        }
        return true;
    }
    /*
     * Metodo que calcula si la temperatura es critica
     * @temperatura -> El valor enviado desde Main.java hasta aqui
     * @return -> false si la temperatura es critica
     */
    public static boolean esCritica(double temperatura) {
        // TODO: >=50
        if (temperatura >= 50) {
            return false;
        }
        return true;
    }
    /*
     * Metodo que clasifica la temperatura
     * @temperatura -> El valor enviado desde Main.java hasta aqui
     * @return -> regresa BAJA, NORMAL o ALTA depndiendo el nivel de temperatura
     */
    public static String clasificar(double temperatura) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        if (temperatura < 10) {
            return "BAJA";
        } else if (temperatura >= 10 && temperatura <= 35) {
            return "NORMAL";
        } else {
            return "ALTA";
        }
    }
}
