import java.util.Scanner;

public class U2Service {
    double limiteMin = -20;
    double limiteMax = 60;

    public static boolean esRangoValido(double t, double limiteMin, double limiteMax) {
        // TODO: -20..60
        if(t >=limiteMin && t <=limiteMax ){
            return true;
        }
        return false;
    }
    public static boolean esCritica(double t) {
        // TODO: >=50
        return t >= 50;
    }
    public static String clasificar(double t) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        String temperatura = "";
        if(t <10){
            temperatura = "BAJA";
            return temperatura;
        }
        if(t >= 10 && t<= 35){
            temperatura = "NORMAL";
            return temperatura;
        }
        if(t > 35){
            temperatura = "ALTA";
            return temperatura;
        }
        return temperatura;
    }

    public  static double validarDouble(String mensaje, Scanner scanner){
        double t = 0;
        System.out.println(mensaje);
        if(scanner.hasNextDouble()){
            t = scanner.nextDouble();
        }
        return t;

    }
}
