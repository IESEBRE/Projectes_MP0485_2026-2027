package exercicis;

import java.util.Arrays;

import static exercicis.Exercici8.vectorDigits;

public class Exercici13 {


    static void main() {
        IO.println(numVector(vectorDigits(1234)));
        IO.println(numVector(vectorDigits(0)));
        IO.println(numVector(vectorDigits(-1234)));
        IO.println(numVector(new int[]{9,8,7,6}));
        IO.println(numVector(new int[]{-9,8,7,6}));
        IO.println(numVector(new int[]{9,-8,7,6}));
        IO.println(numVector(new int[]{}));
        IO.println(numVector(null));
        IO.println(numVector(new int[]{0}));
        IO.println(numVector(new int[]{3}));
        IO.println(numVector(new int[]{-3}));
    }


    public static int numVector(int[] numero){
        //Tractament de casos especials
        if(numero==null || numero.length==0) return 0;

        //Declaració de variables
        boolean esNegatiu;
        int resultat=0;

        //Primer mirem si el paràmetre és negatiu
        //En cas afirmatiu el passem a positiu i ho anotem
        if(esNegatiu = numero[0]<0) numero[0]*=-1;
        //numero és positiu

        int potencia10=1;    //10 elevat a la 0 val 1
        for (int i = numero.length-1; i >= 0; i--) {
            resultat+=  numero[i]*potencia10;
            potencia10*=10;
        }

        //Si el paràmetre era negatiu passem a negatiu el primer dígit del vector i el resultat
        if(esNegatiu) {
            resultat *= -1;
            numero[0] *= -1;
        }

        return resultat;
    }



}
