package exercicis;

import java.util.Arrays;

public class Exercici8 {

    static void main() {
        IO.println(Arrays.toString(vectorDigits(1234)));
        IO.println(Arrays.toString(vectorDigits(0)));
        IO.println(Arrays.toString(vectorDigits(-1234)));
        IO.println(Arrays.toString(vectorDigits(1234)));
        IO.println(Arrays.toString(vectorDigitsV2(1234)));
        IO.println(Arrays.toString(vectorDigitsV2(0)));
        IO.println(Arrays.toString(vectorDigitsV2(-1234)));
        IO.println(Arrays.toString(vectorDigitsV2(1234)));
    }

    public static int[] vectorDigits(int n){
        //Declaració de variables
        boolean esNegatiu;
        int[] resultat;

        //Primer mirem si el paràmetre és negatiu
        //En cas afirmatiu el passem a positiu i ho anotem
        if(esNegatiu = n<0) n*=-1;
        //n és positiu

        //Instanciem el vector a partir de la longitud de n com a String
        resultat=new int[Integer.toString(n).length()]; //(n+"").length()

        //Versió 1. Tractant n com a String
        String nCadena= Integer.toString(n);
        for (int i = 0; i < nCadena.length(); i++) {
            resultat[i]=  Integer.parseInt(Character.toString(nCadena.charAt(i)));
            //Integer.parseInt(""+nCadena.charAt(i));
        }

        //Si el pràmetre era negatiu passem a negatiu el primer dígit del vector
        if(esNegatiu) resultat[0]*=-1;

        return resultat;
    }

    public static int[] vectorDigitsV2(int n){
        //Declaració de variables
        boolean esNegatiu;
        int[] resultat;

        //Primer mirem si el paràmetre és negatiu
        //En cas afirmatiu el passem a positiu i ho anotem
        if(esNegatiu = n<0) n*=-1;
        //n és positiu

        //Instanciem el vector a partir de la longitud de n com a String
        resultat=new int[Integer.toString(n).length()]; //(n+"").length()

        //Versió 2. Tractant n com a número
        for (int i = resultat.length-1; i >= 0; i--) {
            resultat[i]=  n%10;
            n/=10;
        }

        //Si el pràmetre era negatiu passem a negatiu el primer dígit del vector
        if(esNegatiu) resultat[0]*=-1;


        return resultat;
    }




}
