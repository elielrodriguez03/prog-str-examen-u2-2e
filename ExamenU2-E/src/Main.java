import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Declaracion de variables
        boolean alerta = false;
        int validas = 0;
        int bajas = 0;
        int normales = 0;
        int altas = 0;

        while (true) {
            System.out.print("Temperatura -999 para terminar: ");

            if(!sc.hasNextDouble()){
                System.out.println("Entrada invalida");
                return;
            }

            double t = sc.nextDouble();

            // Validación de salida
            if(t==-999) {
            break;
            }

            if (!U2Service.esRangoValido(t)){
                System.out.println("Lectura fuera de rango");
                continue;
            }

            // Aumentar válidas
            validas++;

            if (U2Service.esCritica(t)){
                System.out.println("ALERTA CRÍTICA");
                alerta = true;
                break;
            }

            String c = U2Service.clasificar(t);

            if (c.equals("BAJA")) {
                bajas++;
            } else if (c.equals("NORMAL")){
                normales++;
            } else {
                altas++;
            }
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);

        if (alerta) {
            System.out.println("ALERTA CRÍTICA.");
        }

        sc.close();
    }
}