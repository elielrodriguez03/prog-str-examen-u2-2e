import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        boolean alertaCritica = false;
        double temperatura = 0.0;
        int lecturasValidas = 0, bajas = 0, normales = 0, altas = 0;

        while (true) {
            System.out.println(" --- Monitoreo de temperatura --- ");
            System.out.print("Ingrese la emperatura (-999 para terminar) : ");
            if (sc.hasNextDouble()){
                temperatura = sc.nextDouble();
            } else {
                System.out.println("Entrada inválida");
                return;
            }

            //Validacion de temperatura == -999 entonces break
            if (temperatura == -999){
                System.out.println(" - Terminando la repeticion - ");
                break;
            }
            if (!U2Service.esRangoValido(temperatura)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }
           //Aumentar validas +1
            lecturasValidas += 1;
            System.out.println("Temperatura validada");

            if (!U2Service.esCritica(temperatura)) {
                System.out.println("ALERTA CRÍTICA");
                alertaCritica = true;
                break;
            }

            String clasificacion = U2Service.clasificar(temperatura);
            //Si c es igual a BAJA, entonces aumentar bajas +1
            if (clasificacion.equals("BAJA")) {
                bajas++;
            } else if (clasificacion.equals("NORMAL")){
                normales++;
            }
            else altas++;
        }

        System.out.println(" === RESUMEN === ");
        System.out.println(" - Lecturas válidas : " + lecturasValidas);
        System.out.println(" - Bajas : " + bajas);
        System.out.println(" - Normales: " + normales);
        System.out.println(" - Altas: " + altas);

        //Notificar si hubo alerta critica
        if (alertaCritica){
            System.out.println(" - Hubo alerta critica - ");
        }
    }
}
