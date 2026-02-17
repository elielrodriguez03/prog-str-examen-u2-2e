
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        U2Service U2Service = new U2Service();

        //Declaración de variables
        boolean alerta = false;
        double t;

        //Ciclo hasta que el usuario ingrese (-999)
        while (true) {

            //Pedir temperatura
            System.out.print("Temperatura (-999 para terminar): ");
            t = sc.nextDouble();

            //Validación de entrada (que sea double)
            U2Service.esEntradaValida(double t);

            if (U2Service.esRangoValido == true) {
                U2Service.esCritica(double t);
            }

            clasificar(double t)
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
            if () {bajas++;}//Si c es igual a BAJA, entonces aumentar bajas +1
            else if (c.equals("NORMAL")) normales++;
            else altas++;
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        //Notificar si hubo alerta critica
        if (conteoAlertas > 0) {
            System.out.println("Alertas críticas: " + conteoAlertas);
        }
    }
}