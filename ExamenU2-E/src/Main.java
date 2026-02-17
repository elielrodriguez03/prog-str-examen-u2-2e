import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int lecturasValidas = 0;
        int bajas = 0;
        int normales = 0;
        int altas = 0;
        boolean huboCritica = false;

        while (true) {
            System.out.print("Ingresa temperatura (-999 para terminar): ");

            if (!sc.hasNextDouble()) {
                System.out.println("Entrada invalida");
                return;
            }

            double t = sc.nextDouble();

            if (t == -999) {
                break;
            }

            if (!U2Service.esRangoValido(t)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }

            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRITICA");
                huboCritica = true;
                break;
            }

            lecturasValidas++;

            String tipo = U2Service.clasificar(t);
            if (tipo.equals("BAJA")) {
                bajas++;
            } else if (tipo.equals("NORMAL")) {
                normales++;
            } else {
                altas++;
            }
        }

        System.out.println("Lecturas válidas: " + lecturasValidas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);

        if (huboCritica) {
            System.out.println("Se detecto alerta crítica.");
        }
    }
}
