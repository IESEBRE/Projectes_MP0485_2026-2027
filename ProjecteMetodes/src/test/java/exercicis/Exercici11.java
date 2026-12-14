package exercicis;

public class Exercici11 {

    static void main() {
        IO.println(buscaCadena(null, "jkjk", 45));
        IO.println(buscaCadena("jkjk", null,45));
        IO.println(buscaCadena(null, null, 45));
        IO.println(buscaCadena("Hola", "la", -45));
        IO.println(buscaCadena("Hola", "le", -45));
        IO.println(buscaCadena("Hola", "", 45));
        IO.println(buscaCadena("Hola", "", 2));
        IO.println(buscaCadena("Hola", "gf", 45));
        IO.println(buscaCadena("Hola", "la", 1));
        IO.println(buscaCadena("Hola", "la", 3));
        IO.println(buscaCadena("Hola", "le", 1));
        IO.println(buscaCadena("Hola", "le", 3));

    }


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
