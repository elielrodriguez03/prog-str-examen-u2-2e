import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        boolean alerta = false;
        int contadorValidas = 0;
        int bajas = 0;
        int normales = 0;
        int altas = 0;
        int contadorAlertas = 0;

        while (true) {
            double t;
            t = U2Service.validarDouble("Temperatura (-999 para terminar): ", sc);
            //Validacion de t == -999 entonces break
                if (t == -999) {
                    break;
                }

            if (!U2Service.esRangoValido(t, -20, 60)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }

           //Aumetar validas +1
            contadorValidas++;

            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRÍTICA");
                alerta = true;
                contadorAlertas++;
                break;
            }

            String c = U2Service.clasificar(t);
            if (c.equals("BAJA")) {bajas++;}//Si c es igual a BAJA, entonces aumentar bajas +1
            else if (c.equals("NORMAL")) normales++;
            else altas++;
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + contadorValidas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        //Notificar si hubo alerta critica
        System.out.println("Hubo :"+contadorAlertas+" criticas");

    }
}
