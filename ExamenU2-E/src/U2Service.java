//import tests.U2ServiceTest;

public class U2Service {

    public static boolean esRangoValido(double t, int validas) {
        if(t>=-20&&t<60){
            System.out.println("Temperatura valida");
            int i = validas++;

        }
        // TODO: -20..60
        return false;
    }
    public static boolean esCritica(double t) {
        if(t>=50){
            System.out.println("TEMPERATURA CRITICA");
        }
        // TODO: >=50
        return false;
    }
    public static String clasificar(double t) {
        if(t<10){
            return "BAJA";

        }else if(t>=10&&t<=35){
            return "NORMAL";
        } else if (t>35) {
            return "ALTA";
            
        }
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        return "";
    }
}
