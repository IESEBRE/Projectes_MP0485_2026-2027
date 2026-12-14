package org.example;

import static code.insebre.primerdam.mp0485.Cadena.buscaCadena;
import static code.insebre.primerdam.mp0485.Numero.numVector;
import static code.insebre.primerdam.mp0485.Numero.sumaNaturals;

public class Prova {

    static void main() {
        IO.println(sumaNaturals(-4));
        IO.println(sumaNaturals(0));
        IO.println(sumaNaturals(4));
        //IO.println(sumaNaturals(Integer.MAX_VALUE));
        IO.println(numVector(new int[]{0}));
        IO.println(numVector(new int[]{3}));
        IO.println(numVector(new int[]{-3}));

        IO.println(buscaCadena(null, "jkjk", 45));
        IO.println(buscaCadena("jkjk", null,45));
        IO.println(buscaCadena(null, null, 45));
        IO.println(buscaCadena("Hola", "la", -45));
        IO.println(buscaCadena("Hola", "le", -45));
        IO.println(buscaCadena("Hola", "", 45));
        IO.println(buscaCadena("Hola", "", 2));
        IO.println(buscaCadena("Hola", "gf", 45));
        IO.println(buscaCadena("Hola", "la", 1));
        IO.println(buscaCadena("Hola", "la", 3));
        IO.println(buscaCadena("Hola", "le", 1));
        IO.println(buscaCadena("Hola", "le", 3));

    }


}
