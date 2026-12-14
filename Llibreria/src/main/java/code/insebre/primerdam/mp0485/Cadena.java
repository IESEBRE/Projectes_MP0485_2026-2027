package code.insebre.primerdam.mp0485;

public class Cadena {


    /**
     * Mostra la posició d'una cadena dins d'una altra a partir d'una posició especificada
     * @param primer la cadena on busquem
     * @param segon la cadena que busquem
     * @param numero la posició a partir de la qual busquem
     * @return la posició d'una cadena dins d'una altra a partir d'una posició especificada.
     * Si alguna de les cadenes és null retorna -1. Si el numero és negatiu actua com si valgués 0.
     * Si la cadena buscada és buida retorna el menor entre la llargada del text buscat i el numero.
     * Si el número és més llarg que la llargada del text on busquem, retorna -1.
     */
    public static int buscaCadena(String primer, String segon, int numero){
        //Tractament dels casos especials
        if(primer==null || segon==null) return -1;
        if(numero<0) numero=0;
        if(segon.isEmpty()) return numero<primer.length()? numero:primer.length();
        if(numero>primer.length()) return -1;

        //Si arribem aquí utilitzem indexOf per retornar el resultat esperat
        return primer.indexOf(segon, numero);
    }
}
