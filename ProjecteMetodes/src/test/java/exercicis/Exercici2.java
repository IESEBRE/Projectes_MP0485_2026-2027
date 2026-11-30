package exercicis;

public class Exercici2 {

    static void main() {

        mostraVarisCaracters(25);
        mostraVarisCaracters(-25);
        mostraVarisCaracters(0);

    }


    public static void mostraVarisCaracters(int quantitat){

        //Mostrem els caracters aleatoris dins un bucle, cridant al mètode retornaCaracter de l'exercici1
        for (int i = 0; i < quantitat; i++) {
            IO.print(Exercici1.retornaCaracter());
        }

    }


}
