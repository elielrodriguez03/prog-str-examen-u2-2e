import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        boolean alerta = false;
        int bajas = 0;
        int altas = 0;
        int normales = 0;
        int validas = 0;

        while (true) {

            System.out.println("------------------------------------------------------------------------");
            double t = U2Service.validarDouble(sc,"Ingresa una temperatura para registrar: (-999 para terminar):");

            if (t == -999) break;
            //Validacion de t == -999 entonces break

            if (!U2Service.esRangoValido(t)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }

           //Aumetar validas +1

            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRÍTICA");
                alerta = true;
                break;
            }

            String c = U2Service.clasificar(t);


            if (c.equals("BAJA")) {bajas++;}//Si c es igual a BAJA, entonces aumentar bajas +1
            else if (c.equals("NORMAL")) normales++;
            else altas++;

            System.out.println("Temperatura almacenada.");
        }

        validas = bajas + altas + normales;

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        if(alerta) System.out.println("------------HUBO ALERTA CRITICA----------------");
        //Notificar si hubo alerta critica

    }
}
