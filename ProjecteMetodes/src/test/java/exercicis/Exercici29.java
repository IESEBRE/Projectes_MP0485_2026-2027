package exercicis;

public class Exercici29 {

    static void main() {
        IO.println(mcd(5,3));
        IO.println(mcd(3,5));
        IO.println(mcd(5,5));
        IO.println(mcd(48,16));
        IO.println(mcd(48,32));
    }

    public static int mcd(int a, int b){
        //Cas de parada --> no recursiu
        if(a==b) return a;
        //Casos resursius
        if(a<b) return mcd(a, b-a);
        else return mcd(a-b, b);
    }

}
