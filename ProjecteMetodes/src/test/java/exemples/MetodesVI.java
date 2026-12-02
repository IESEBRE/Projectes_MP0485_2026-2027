package exemples;

public class MetodesVI {

    static void main() {
        IO.println(factorial(0));
        IO.println(factorial(1));
        IO.println(factorial(2));
        IO.println(factorial(5));
        IO.println(factorial(454444540));


    }


    public static int factorial(int n){
        //Tracto el cas de parada
        if(n==0 || n==1) return 1;
        //Tractem el cas recursiu
        return n*factorial(n-1);
    }




}
