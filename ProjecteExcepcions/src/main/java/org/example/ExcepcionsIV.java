package org.example;

public class ExcepcionsIV {

    static void main() {

        int numero=0;

        /*do{
            try {
                numero = Integer.parseInt(IO.readln("Escriu un valor entre 1 i 10: "));
            }catch(NumberFormatException ex){
                numero=77;                      //posem un valor que obligue a entrar dins l'else
            }
            if(numero>=1 && numero<=10) break;
            else IO.println("Ha de ser un número enter entre 1 i 10. Torna-ho a intentar...");
        }while(true);*/

        do{
            try {
                numero = Integer.parseInt(IO.readln("Escriu un valor entre 1 i 10: "));
                if (numero >= 1 && numero <= 10) break;
                else throw new NumberFormatException();     //obliguem al codi a passar pel catch
            }catch(NumberFormatException ex){
                IO.println("Ha de ser un número enter entre 1 i 10. Torna-ho a intentar...");
            }
        }while(true);



    }



}
