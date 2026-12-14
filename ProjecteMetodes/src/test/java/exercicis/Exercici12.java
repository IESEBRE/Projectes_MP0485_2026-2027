package exercicis;

import java.util.Scanner;

import static exercicis.Exercici11.buscaCadena;

public class Exercici12 {

    static void main() {
        //Declaració de variables
        String frases="";                 //frases inicials introduïdes per l'usuari
        Scanner ent = new Scanner(System.in);
        int comptador=0;              //guardem quantes vegades apareix el caracter a la frase
        int index;                    //rebrà les posicions on es troba el caracter dins de les frases

        //Lectura de les frases inicials
        System.out.println("Escriu una o més línies de text i el '.' per acabar: ");
        do{
            //A cada iteració llegim una sola línia
            String frase= ent.nextLine().trim();
            frases=frases+"\n"+frase;                    //concatenem la nova frase (com sumar) posant un salt de línia pel mig
            //Si la frase acaba en punt sortim del bucle
            if(frase.endsWith(".")) break;
        }while(true);

        System.out.println("El text és "+frases);


        //Lectura de la cadena
        String text="";
        do{
            System.out.println("Escriu un caracter i acaba en INTRO: ");
            //No llegim el caracter aquí per què NO estem segurs que n'hi haurà mínim un
            text= ent.nextLine();
            if(text.isEmpty()) System.out.println("Has d'escriure mínim un caracter.");
            else {
                break;
            }
        }while(true);

        System.out.println("El text a buscar és el '"+text+"'.");

        //Comptem i mostrem la solució  --> usarem el mètode indexOf
        index=0;        //inicialitzo a la posició de més a l'esquerra
        do {
            index=buscaCadena(frases, text,index);
            if(index!=-1) comptador++;      //hem trobat el  caracter i incrementem comptador
            else break;
            //Passem al caracter següent del trobat per evitar el bucle infinit
            index++;
        }while(true);

        System.out.printf("El caràcter ‘%s’ apareix %d vegades dins el text.%n", text, comptador);

    }
}
