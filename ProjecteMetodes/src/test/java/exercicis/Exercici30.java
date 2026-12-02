package exercicis;

public class Exercici30 {

    static void main() {
        IO.println(sumaNaturals(-4));
        IO.println(sumaNaturals(0));
        IO.println(sumaNaturals(4));
        IO.println(sumaNaturals(Integer.MAX_VALUE));

    }

    public static int sumaNaturals(int n){
        //Casos de parada
        if(n<0) return -1;
        if(n==0) return 0;
        //Cas recursiu
        return n+sumaNaturals(n-1);
    }

}
