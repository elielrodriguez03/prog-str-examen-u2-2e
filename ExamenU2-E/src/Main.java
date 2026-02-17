import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        double temperatura = 0.0;
        int validas = 0;
        int bajas = 0;
        int normales = 0;
        int altas = 0;
        boolean alerta = false;

        while (true) {
            System.out.print("Temperatura (-999 para terminar): ");
            if (sc.hasNextDouble()){
                temperatura = sc.nextDouble();
                //Validacion de t == -999 entonces break
                if (temperatura == -999){
                    break;
                }
                if (!U2Service.esRangoValido(temperatura)) {
                    System.out.println("Lectura fuera de rango");
                    continue;
                }

                //Aumetar validas +1
                validas++;
            } else {
                System.out.println("Entrada invalida");
                return;
            }

            if (U2Service.esCritica(temperatura)) {
                System.out.println("ALERTA CRÍTICA");
                alerta = true;
                break;
            }

            String c = U2Service.clasificar(temperatura, bajas, normales, altas);
            if (c.equals("BAJA")) {
                bajas++;
            }//Si c es igual a BAJA, entonces aumentar bajas +1
            else if (c.equals("NORMAL")){
                normales++;
            }
            else altas++;
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        //Notificar si hubo alerta critica
        if (alerta){
            System.out.println("Hay una alerta critica");
        }

    }
}
