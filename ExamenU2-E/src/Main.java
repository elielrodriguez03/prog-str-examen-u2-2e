import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int bajas=0;
        int altas=0;
        int normal=0;
        int critica=0;
        double t;
        int validas=0;
        Scanner sc = new Scanner(System.in);
        //declaracion de variables
        boolean alerta = false;

        while (true) {
            System.out.print("Temperatura (-999 para terminar): ");
            if(sc.hasNextDouble()){
                t=sc.nextDouble();
            }
            else {
                System.out.println("Valor invalido caracter");
                continue;
            }
            if(t==-999){
                System.out.println("terminado");
                break;
            }

            if (!U2Service.esRangoValido(t)) {
                System.out.println("Lectura fuera de rango");
                continue;
            }

            validas++;

            if (U2Service.esCritica(t)) {
                System.out.println("ALERTA CRÍTICA");
                critica++;
                alerta = true;
                break;
            }

            String c = U2Service.clasificar(t);
            if (c.equals("baja")) {
                bajas++;
            }//Si c es igual a BAJA, entonces aumentar bajas +1
            if (c.equals("normal")) normal++;
            if (c.equals("alta")) altas++;

        }
        System.out.println("=== RESUMEN ===");
        System.out.println("Lecturas válidas: " + validas);
        System.out.println("Bajas: " + bajas);
        System.out.println("Normales: " + normal);
        System.out.println("Altas: " + altas);
        System.out.println("Criticas"+critica);


    }
}
