package org.example;


import java.util.InputMismatchException;
import java.util.Scanner;

public class ExcepcionsI {

    static void main() {

        int numero;
        double real;
        Scanner ent = new Scanner(System.in);

        try {
            numero = Integer.parseInt(IO.readln("Escriu un número enter: "));
            IO.println("Escriu un número en decimals: ");
            real = ent.nextDouble();

        }catch(NumberFormatException ex){
            //IO.println(ex.getMessage());
            IO.println("Has introduït un valor enter incorrecte.");
        }catch(InputMismatchException ex){
            IO.println("Has introduït un valor decimal incorrecte.");
        }finally{                                   //posem instruccions que volem que s'executen SEMPRE (opcional)
            IO.println("Estic al bloc finally");
            ent.close();
        }

    }


}
