public class U2Service {
    public static boolean esRangoValido(double t) {
        // TODO: -20..60
//        if(t>=-20 && t<= 60) {
//            return true;
//        }else{
//            return false;
//        }
        return (t>=-20 && t<= 60);
    }
    public static boolean esCritica(double t) {
        // TODO: >=50
        return (t>=50);
    }
    public static String clasificar(double t) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        if(t<10){
            return "BAJA";
        }else if(t>=10 && t<=35){
            return "NORMAL";
        }else{
            return "ALTA";
        }

    }
}
