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



}
