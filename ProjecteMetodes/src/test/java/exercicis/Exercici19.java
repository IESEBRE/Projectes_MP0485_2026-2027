package exercicis;

public class Exercici19 {

    static void main() {
        IO.println(reemplassaCaracters(null, 'a', 'b'));
        IO.println(reemplassaCaracters("", 'a', 'b'));
        IO.println(reemplassaCaracters("a aaaaa123aaaaaa a", 'z', 'b'));
        IO.println(reemplassaCaracters("a aaaaa123aaaaaa a", '2', 'b'));
        IO.println(reemplassaCaracters("a aaaaa123aaaaaa a", 'a', 'b'));
    }

    public static String reemplassaCaracters(String text, char primer, char segon){
        //Tractament de casos especials
        //Mirem si el text conté el primer caracter, i sinó retornem el text tal qual
        if(text==null || text.isEmpty() || !text.contains(Character.toString(primer))) return text;


        //Tractament de cas normal --> si arribem aquí sabem que primer està dins del text, però no sabem quantes vegades
        String resultat="";

        //Usem indexOf i substr per acursar el bucle al màxim...
        int inici=0;
        do{
            int fi=text.indexOf(primer, inici);
            //Mirem si hem trobat el caracter primer
            if(fi!=-1){  //l'hem trobat
                resultat+=text.substring(inici, fi)+segon;
                inici=fi+1;
            }
            else{
                resultat+=text.substring(inici);
                break;
            }
        }while(true);


        //Recorrem el text buscant i substituint primer per segon
        /*for (int i = 0; i < text.length(); i++) {
            //Mirem si el caracter actual és o no primer
            if(text.charAt(i)==primer) resultat+=segon;
            else resultat+=text.charAt(i);
        }*/

        return resultat;
    }

}
