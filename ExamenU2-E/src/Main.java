import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        double bajas = 0;
        double altas = 0;
        double normales = 0;
        double t = 0;
        boolean alerta = false;
        double validas= 0;


        while (true) {
            System.out.print("Temperatura (-999 para terminar): ");
            t = sc.nextDouble(); 
            }
            
            
             

            //Validacion de t == -999 entonces break

            if (!U2Service.esRangoValido(t)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }

           //Aumetar validas +1

            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRÍTICA");
                alerta = sc.nextBoolean();
                alerta = true;
            }
           
            String c = U2Service.clasificar(t);
            if (c.equals(bajas) ) {bajas++;} //Si c es igual a BAJA, entonces aumentar bajas +1
            else if (c.equals("NORMAL")) normales++;
            else altas++;

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        //Notificar si hubo alerta critica
        
        }
    }

