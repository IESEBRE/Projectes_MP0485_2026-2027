package exercicis;

public class Exercici20 {

    static void main() {
        IO.println(reemplassaMultipleCaracters(null,' ',' '));
        IO.println(reemplassaMultipleCaracters("",' ',' '));
        IO.println(reemplassaMultipleCaracters("textexans", 'p', 't', 'e', 'x'));
        IO.println(reemplassaMultipleCaracters("textexans", 'p', 't', null));
        IO.println(reemplassaMultipleCaracters("textexans", 'p', 't', new char[]{}));
        IO.println(reemplassaMultipleCaracters("textexans", 'p', 't'));

    }

    public static String reemplassaMultipleCaracters(String text, char primer, char segon, char... varis){
        if(text==null || text.length()==0) return text;

        //Cas normal

        //Creem un String que conté tots els caràcters a substituir
        String buscats=Character.toString(segon);

        if(varis!=null && varis.length!=0){     //mirem si varis conté algun caracter i els concatenem a buscats
            for (int i = 0; i < varis.length; i++) {
                buscats+=Character.toString(varis[i]);
            }
        }

        //Anem a buscar i reemplaçar caracters
        String resultat="";
        for (int i = 0; i < text.length(); i++) {
            //Mirem si el caracter actual éstà contingut a buscats
            if( buscats.indexOf(text.charAt(i))!=-1) resultat+=primer;
            else resultat+=text.charAt(i);
        }

        return resultat;
    }


}
