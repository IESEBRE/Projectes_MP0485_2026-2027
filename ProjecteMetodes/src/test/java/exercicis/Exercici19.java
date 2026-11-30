package exercicis;

public class Exercici19 {

    static void main() {
        IO.println(reemplassaCaracters(null, 'a', 'b'));
        IO.println(reemplassaCaracters("", 'a', 'b'));
        IO.println(reemplassaCaracters("a aaaaa123aaaaaa a", 'z', 'b'));
    }

    public static String reemplassaCaracters(String text, char primer, char segon){
        //Tractament de casos especials
        //Mirem si el text conté el primer caracter, i sinó retornem el text tal qual
        if(text==null || text.isEmpty() || !text.contains(Character.toString(primer))) return text;


        //Tractament de cas normal
        String resultat="";

        //Usem indexOf i substr per acursar el bucle al màxim...
        //Recorrem el text buscant i substituint primer per segon
        for (int i = 0; i < text.length(); i++) {
            //Mirem si el caracter actual és o no primer
            if(text.charAt(i)==primer) resultat+=segon;
            else resultat+=text.charAt(i);
        }

        return resultat;
    }

}
