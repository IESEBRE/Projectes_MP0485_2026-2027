package exercicis;

import java.util.Arrays;

public class Exercici17 {

    static void main() {
        IO.println(tractaParametres());     //no passen cap paràmetre
        IO.println(tractaParametres(new int[]{}));     //passen un vector buit
        IO.println(tractaParametres(null));     //passen un vector buit
        IO.println(Arrays.toString(tractaParametres(-251)));
        IO.println(Arrays.toString(tractaParametres(1, 2, 3)));
        IO.println(Arrays.toString(tractaParametres(new int[]{-1, -2 ,-3})));
    }

    public static int[] tractaParametres(int... numeros){
        //Tractament de casos especials
        //if(numeros.length==0 || numeros==null) return null; --> important tractar primer el cas que mira si el
                                                               // paràmetre és null
        if(numeros==null || numeros.length==0) return null;

        //Tractament del cas normal
        int suma, maxim, minim;
        suma=maxim=minim=numeros[0];        //Comencem assignant a les vars un valor de la mostra, per exemple la 1ª casella

        //Tractem de la 2ª casella en endavant
        for (int i = 1; i < numeros.length; i++) {
            suma+=numeros[i];
            if(maxim<numeros[i]) maxim=numeros[i];
            if(minim>numeros[i]) minim=numeros[i];
        }

        return new int[]{suma, numeros.length, maxim, minim};
    }

}
