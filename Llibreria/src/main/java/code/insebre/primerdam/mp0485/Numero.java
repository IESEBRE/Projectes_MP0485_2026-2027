package code.insebre.primerdam.mp0485;

public class Numero {

    /**
     * Calcula la suma dels n primers números naturals
     * @param n quantitat de números a sumar
     * @return la suma dels números, si la n és positiva, sinó retorna -1
     */
    public static int sumaNaturals(int n){
        //Casos de parada
        if(n<0) return -1;
        if(n==0) return 0;
        //Cas recursiu
        return n+sumaNaturals(n-1);
    }

    /**
     * Torna un vector que conté els dígits del paràmetre.
     * Si és nagatiu només el primer dígit conté el signe.
     * @param n valor que volem convertir
     * @return el vector que conté els dígits de n
     */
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




}
