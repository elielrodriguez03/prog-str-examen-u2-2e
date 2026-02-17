import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        boolean alerta = true;
        int validas=0;
        int bajas=0;
        int normales=0;
        int altas=0;
        int alertas=0;

        while (true) {
            System.out.print("Temperatura (-999 para terminar): ");
            double t;
            while (true){
                if (sc.hasNextDouble()){
                    t= sc.nextDouble();
                    if (t==-999){
                        break;
                    }
                }else {
                    System.out.println("Entrada inválida");
                }
            }
            //Validacion de t == -999 entonces break

            if (!U2Service.esRangoValido(t)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }else {
                validas++;
            }

            //Aumetar validas +1

            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRÍTICA");
                alerta = true;
                alertas++;
                break;

            }

            String c = U2Service.clasificar(t);
            if (c.equals("BAJA")) {bajas++;}//Si c es igual a BAJA, entonces aumentar bajas +1
            else if (c.equals("NORMAL")) normales++;
            else altas++;
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        System.out.println("ALERTA CRITICA "+alertas);
        //Notificar si hubo alerta critica

    }
}
