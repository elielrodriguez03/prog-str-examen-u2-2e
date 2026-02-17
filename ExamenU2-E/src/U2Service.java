public class U2Service {
    public static boolean esRangoValido(double t) {
      if(t <-20 && t >=60 ){
       
      }
        return false;
    }
    public static boolean esCritica(double t) {
        if(t > 50){
            System.out.println("Alerta crítica");

        }
        return false;
    }
    public static String clasificar(double t) {
        if (t<10){
        }
        return "";
    }
}
