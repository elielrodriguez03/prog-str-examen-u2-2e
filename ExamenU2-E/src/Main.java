import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lecturasValidas = 0, bajas = 0, normales = 0, altas = 0;
        boolean alertaCritica = false;

        while (true) {
            System.out.print("Temperatura (-999 para terminar): ");

            // Validación de tipo
            if (!sc.hasNextDouble()) {
                System.out.println("Entrada inválida");
                return;
            }
            double t = sc.nextDouble();

            // Condición de salida
            if (t == -999) break;

            // Validación de rango
            if (!U2Service.esRangoValido(t)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }

            // Validación crítica
            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRÍTICA");
                alertaCritica = true;
                break;
            }

            // Clasificación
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

        // Resumen final
        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + lecturasValidas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        if (alertaCritica) {
            System.out.println("Se detectó una alerta crítica.");
        }
    }
}
