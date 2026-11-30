package exercicis;

import java.util.Arrays;

public class Exercici18 {

    static void main() {
        IO.println(ompleVectorFloats());     //no passen cap paràmetre
        IO.println(ompleVectorFloats(new float[]{}));     //passen un vector buit
        IO.println(ompleVectorFloats(null));     //passen un vector buit
        IO.println(Arrays.toString(ompleVectorFloats(-251)));
        IO.println(Arrays.toString(ompleVectorFloats(1, 2, 3)));
        IO.println(Arrays.toString(ompleVectorFloats(new float[]{-1, -2 ,-3})));
    }

    public static float[] ompleVectorFloats(float... numeros){
        //Tractament de casos especials
        if(numeros==null || numeros.length==0) return null;

        return numeros;
    }
}
