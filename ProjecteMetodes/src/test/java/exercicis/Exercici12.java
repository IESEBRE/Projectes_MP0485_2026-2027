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
        System.out.println("Introduix un text acabat en punt:");
        do{
            //A cada iteració llegim una sola línia
            String frase= ent.nextLine().trim();
            frases=frases+"\n"+frase;                    //concatenem la nova frase (com sumar) posant un salt de línia pel mig
            //Si la frase acaba en punt sortim del bucle
            if(frase.endsWith(".")) break;
        }while(true);

        //Lectura de la subcadena
        String text="";
        do{
            System.out.println("Introduix una subcadena a buscar:");
            //No llegim el caracter aquí per què NO estem segurs que n'hi haurà mínim un
            text= ent.nextLine();
            if(text.isEmpty()) System.out.println("Has d'escriure mínim un caracter.");
            else {
                break;
            }
        }while(true);

        //Mostrem la solució  --> usarem el mètode buscaCadena
        System.out.println("La subcadena apareix a les posicions:.");
        index=0;        //inicialitzo a la posició de més a l'esquerra
        do {
            index=buscaCadena(frases, text,index);
            if(index!=-1) {
                comptador++;
                IO.println(index);      //hem trobat la subcadena i mostro la posició
            }
            else break;
            //Passem al caracter següent del trobat per evitar el bucle infinit
            index++;
        }while(true);

        System.out.printf("%nTotal d'aparicions: %d%n", comptador);

    }
}
