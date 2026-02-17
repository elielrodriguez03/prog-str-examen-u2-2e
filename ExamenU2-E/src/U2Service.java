
public class U2Service {
    public static boolean esRangoValido(double t) {
        // TODO: -20..60
        if(t>=-20&&t<=60){
            return true;
        }
        else {
            return false;
        }

    }
    public static boolean esCritica(double t) {
        // TODO: >=50
        if(t>=50){
            return true;
        }
        return false;
    }
    public static String clasificar(double t) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        if(t<10){
            return "baja";
        }
        if(t>=10&&t<=35){
            return "normal";
        }
        if(t>35&&t<50){
            return "alta";
        }
        else {
            return "critica";
        }


    }
}

