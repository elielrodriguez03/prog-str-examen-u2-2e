import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        int validas = 0, bajas = 0, normales = 0, altas = 0;
        String resultadoDeClasificacion;
        boolean alerta = false;

        double temperaturaIngresada;
        while (true){
            System.out.print("Ingresa la temperatura (-999 para salir): ");

            if (!sc.hasNextDouble()){
                System.out.println("Entrada inválida");
                sc.next();
                continue;
            }
            temperaturaIngresada = sc.nextDouble();
            sc.nextLine();

            if (temperaturaIngresada == -999){
                break;
            }

            if (!U2Service.esRangoValido(temperaturaIngresada)){
                System.out.println("Lectura fuera de rango (-20 a 60)");
                continue;
            }

            if (U2Service.esCritica(temperaturaIngresada)){
                System.out.println("ALERTA CRÍTICA");
                alerta = true;
                break;
            }

            validas++;
            resultadoDeClasificacion = U2Service.clasificar(temperaturaIngresada);
            if (resultadoDeClasificacion.equals("BAJA")){
                System.out.println("Temperatura registrada: baja");
                bajas++;
            }
            else if (resultadoDeClasificacion.equals("NORMAL")){
                System.out.println("Temperatura registrada: normal");
                normales++;
            }
            else {
                System.out.println("Temperatura registrada: alta");
                altas++;
            }
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        System.out.println("Alerta crítica? " + alerta);
    }
}
