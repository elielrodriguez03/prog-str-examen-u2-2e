import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int lecturasValidas = 0;
        int bajas = 0;
        int normales = 0;
        int altas = 0;
        boolean alertaCritica = false;

        while (true) {
            System.out.print("Ingresa la temperatura (-999 para terminar): ");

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
                System.out.println("ALERTA CRÍTICA");
                alertaCritica = true;
                break;
            }
            lecturasValidas++;
            String clasificacion = U2Service.clasificar(t);

            switch (clasificacion) {
                case "BAJA":
                    bajas++;
                    break;
                case "NORMAL":
                    normales++;
                    break;
                case "ALTA":
                    altas++;
                    break;
            }
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + lecturasValidas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);

        if (alertaCritica) {
            System.out.println("Se detecto una alerta critica");
        }
        sc.close();

    }
}

