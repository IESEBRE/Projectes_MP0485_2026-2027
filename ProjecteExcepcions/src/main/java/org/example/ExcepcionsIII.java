package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExcepcionsIII {

    static void main() {


        int numero=0;
        double real;
        Scanner ent = new Scanner(System.in);

        try {
            numero = Integer.parseInt(IO.readln("Escriu un número enter: "));
            IO.println("Escriu un número en decimals: ");
            real = ent.nextDouble();
            int[] vector=null;
            IO.println(vector.length);

        } catch(NumberFormatException ex){
            IO.println("Has introduït un valor enter incorrecte.");
        } catch(NullPointerException ex){           //és la més específica i l'he de posar dalt de tot
            IO.println("Hi ha hagut un accés a un objecte null");
        } catch(InputMismatchException ex){
            IO.println("Has introduït un valor decimal incorrecte.");
        } catch (RuntimeException ex) {  //podem capturar vàries excepcions posant una classe superior dins la jerarquia de les excepcions
            IO.println("Has introduït un valor incorrecte.");
        } catch(Exception ex){          //puc posar una classe més general baix d'una més específica
            IO.println("Ha ocorregut una excepció que no és filla de RunTimeException");
        } finally {                                   //posem instruccions que volem que s'executen SEMPRE (opcional)
            IO.println("Estic al bloc finally");
            ent.close();
        }

        IO.println(numero);

    }


}
