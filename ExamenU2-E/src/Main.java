import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //declaracion de variables
        final double EXIT=-999;
        boolean alerta = false;
        int bajas = 0;
        int altas=0;
        int normales=0;
        int countAlerta=0;
        int lecturasValidas=0;

        while (true){
            double temperature = 0;
            System.out.print("Temperatura (-999 para terminar): ");
            if(!sc.hasNextDouble()){
                System.out.println("Entrada invalida");
                return;
            }

            if (U2Service.esRangoValido(temperature)){
                temperature = sc.nextDouble();
                if (U2Service.esCritica(temperature)) {
                    System.out.println("ALERTA CRÍTICA");
                    alerta = true;
                    countAlerta++;
                    break;
                }
            }else {
                continue;
            }

            //Validacion de t == -999 entonces break
            if(temperature==EXIT){
                break;
            }


            //Aumetar validas +1
            if (U2Service.esRangoValido(temperature)){
                lecturasValidas++;
            }

            String validate = U2Service.clasificar(temperature);
            if(validate.equals("BAJA")){
                bajas++;
            }else if(validate.equals("NORMAL")){
                normales++;
            }else if(validate.equals("ALTA")){
                altas++;
            }
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + lecturasValidas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normales);
        System.out.println("Altas: " + altas);
        //Notificar si hubo alerta critica
        System.out.println("Alerta: "+countAlerta);

    }
}
