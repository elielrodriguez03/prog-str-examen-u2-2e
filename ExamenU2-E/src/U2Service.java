
import java.util.Scanner;

public class U2Service {

    static Scanner sc = new Scanner(System.in);

    public U2Service() {
    }

    public static double esEntradaValida(double t) {
        if (sc.hasNextDouble()) {
            return t;
        } else {
            System.out.println("Entrada inválida.");
        }
    }
    public static boolean esRangoValido(double t) {
        // TODO: TEMPERATURAS < -20 Y > 6O INVÁLIDAS
        if (t >= -20 && t <= 60) {
            return true;
        } else {
            System.out.println("Lectura fuera de rango");
        }
    }

    public static boolean esCritica(double t) {
        // TODO: >=50

        return false;
    }
    public static String clasificar(double t) {
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        return "";
    }
}
