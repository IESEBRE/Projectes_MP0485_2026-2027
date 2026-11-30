package exercicis;

public class Exercici4 {


    static void main() {
        IO.println(insertaCadena("abcde","123", 3));
        IO.println(insertaCadena(null,"123", 3));
        IO.println(insertaCadena("abcde",null, 3));
        IO.println(insertaCadena(null,null, 3));
        IO.println(insertaCadena("abcde","123", 0));
        IO.println(insertaCadena("abcde","123", -3));
        IO.println(insertaCadena("abcde","123", "abcde".length()));
        IO.println(insertaCadena("abcde","123", "abcde".length()+3));

    }

    public static String insertaCadena(String primer, String segon, int numero){
        //Tractament dels casos especials
        if(primer==null && segon==null) return null;
        if(primer==null) return segon;
        if(segon==null) return primer;
        if(numero<0) numero=0;
        if(numero>primer.length()) numero=primer.length();

        //Si arribem aquí hem d'insertar el segon dins el primer a la posicio indicada pel número
        return primer.substring(0, numero)+segon+primer.substring(numero);
    }
}
