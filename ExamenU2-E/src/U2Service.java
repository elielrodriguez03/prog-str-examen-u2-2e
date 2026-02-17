import java.util.Scanner;

public class U2Service {
    public static boolean esRangoValido(double t) {
        if (t >= -20 && t <= 60){
            return true;
        }
        return false;
    }
    public static boolean esCritica(double t) {
        if (t >= 50){
            return true;
        }
        // TODO: >=50
        return false;
    }
    public static String clasificar(double t) {
        if (t < 10){
            return "BAJA";
        } else if (t < 35) {
            return "NORMAL";
        } else return "ALTA";

    }

    public static double validarDouble(Scanner sc, String mensaje){
        double num;
        while(true){
            System.out.println(mensaje);
            if(sc.hasNextDouble()){
                num = sc.nextDouble();
                return num;
            }
            System.out.println("Ingresa un valor numerico.");
            sc.nextLine();
        }
    }
}
