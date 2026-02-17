public class U2Service {
    public static boolean esRangoValido(double t) {
        boolean validacion=true;
       if (t<-20 && t>60){
           System.out.println("Lectura fuera de rango");
           validacion=false;
       }else {
           validacion=true;
       }
        // TODO: -20..60
        return validacion;
    }
    public static boolean esCritica(double t) {
        boolean alerta=true;
        if (t>=50){
            alerta=true;
        }else {
            alerta=false;
        }
        // TODO: >=50
        return alerta;
    }
    public static String clasificar(double t) {
        String clasificacion=" ";
        if (t<10){
            clasificacion="BAJA";
        } else if (t>35) {
            clasificacion="ALTA";
        }else {
            clasificacion="NORMAL";
        }
        // TODO: BAJA (<10), NORMAL (10..35), ALTA (>35)
        return clasificacion;
    }
}
