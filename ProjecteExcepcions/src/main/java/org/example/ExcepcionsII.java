package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExcepcionsII {

    static void main() {

        int numero;
        double real;
        Scanner ent = new Scanner(System.in);

        try {
            numero = Integer.parseInt(IO.readln("Escriu un número enter: "));
            IO.println("Escriu un número en decimals: ");
            real = ent.nextDouble();

        }catch(NumberFormatException | InputMismatchException ex){  //podem capturar vàries excepcions si tenen el mateix tractament
            IO.println("Has introduït un valor incorrecte.");
        }finally{                                   //posem instruccions que volem que s'executen SEMPRE (opcional)
            IO.println("Estic al bloc finally");
            ent.close();
        }

    }



}
