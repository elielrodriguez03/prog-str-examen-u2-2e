public class U2Service {
    final static int MIN_VALID = -20, MAX_VALID = 60;
    final static int MAX_CRITIC = 50;
    final static int MAX_CLAS_LOW = 10, MAX_CLAS_NORMAL = 35;

    /**
     * Verifica que la temperatura se encuentre entre los rangos válidos
     * @param t -> La temperatura ingresada
     * @return boolean -> True si t se encuentra dentro del rango, false si no
     */
    public static boolean esRangoValido(double t) {
        return !(t<MIN_VALID || t>MAX_VALID);
    }

    /**
     * Verifica si la temperatura es crítica
     * @param t -> La temperatura ingresada
     * @return boolean -> True si t es mayor o igual al valor crítico, false si no
     */
    public static boolean esCritica(double t) {
        return t>=MAX_CRITIC;
    }

    /**
     * Clasifica la temperatura entre BAJA, NORMAL y ALTA
     * @param t -> La temperatura ingresada
     * @return String -> "BAJA" si t menor al rango bajo, "NORMAL" entre bajo y alto, sino "ALTA"
     */
    public static String clasificar(double t) {
        if (t<MAX_CLAS_LOW){
            return "BAJA";
        }
        return (t<=MAX_CLAS_NORMAL) ? "NORMAL" : "ALTA";
    }
}
