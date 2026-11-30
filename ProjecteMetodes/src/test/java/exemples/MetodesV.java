package exemples;

public class MetodesV {

    static void main() {

        //Anem a cridar al mètode de baix
        IO.println(numeroVariableParams());
        IO.println(numeroVariableParams(1));
        IO.println(numeroVariableParams(1, 2, 3, 4, 5, 6, 7, 8, 9, 0));
        IO.println(numeroVariableParams(new int[]{1, 2, 3, 4, 5, 6}));
        IO.println(numeroVariableParams(null));


    }


    //Número variable de paràmetres  --> podem passar de 0 a n paràmetres
    public static int numeroVariableParams(int... params) {
        //Sempre tractarem el paràmetre null com a cas especial
        if (params == null) return 0;

        int suma = 0;
        for (int i = 0; i < params.length; i++) {
            suma += params[i];
        }

        return suma;

    }

    //Se poden barrejar paràmetres no variables en variables
    //En este cas el variable ha d'anar al final de la llista de params
    public static int numeroVariableParams(float f, int... params) {

        return 0;

    }
}