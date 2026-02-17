public class U2Service {

    static final double MINIMUMRANGE=-20;
    static final double MAXIMUMRANGE=60;
    static final double TEMPBAJA=10;
    static final double TEMPNORMAL=35;
    static final double CRITICA=50;


    /**
     * Metodo para validar que un valor esta en rango
     * @param temperature -> double
     * @return -> boolean
     */
    public static boolean esRangoValido(double temperature) {
        // TODO: -20..60
        if (temperature<MINIMUMRANGE || temperature>MAXIMUMRANGE){
            System.out.println("Lectura fuera de rango");
            return false;
        }else {
            return true;
        }

    }

    /**
     * Metodo para validar que un valor es mayor que dicho rango
     * @param temperature -> double
     * @return -> boolean
     */
    public static boolean esCritica(double temperature) {
        // TODO: >=50
        if(temperature>=CRITICA && esRangoValido(temperature)){
            return true;
        }else {
            return false;
        }
    }

    /**
     * Metodo que valida valores y los convierte a String
     * @param temperature ->  double
     * @return -> String
     */
    public static String clasificar(double temperature) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        if (temperature<TEMPBAJA && temperature>MINIMUMRANGE){
            return "BAJA";
        }else if (temperature>=TEMPBAJA && temperature<=35){
            return "NORMAL";
        }else if(temperature>TEMPNORMAL ){
            return "ALTA";
        }
        return "";
    }


}
