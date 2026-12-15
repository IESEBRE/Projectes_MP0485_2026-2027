package org.example;

public class ExcepcionsV {

    static void main() {
        String cadena="Bon dia";

        int posicio=Integer.parseInt(IO.readln("Quina posició de la cadena vols mostrar:"));
        try{
            IO.println(cadena.charAt(posicio));
        }catch(StringIndexOutOfBoundsException ex){
            IO.println("La posició que has triat era incorrecta...");
        }
    }

}
