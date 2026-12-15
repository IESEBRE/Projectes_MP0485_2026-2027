package org.example;

public class MetodesI {

    /**
     * Mostra el valor del paràmetre
     * @param param valor a mostrar
     * @throws NumberFormatException si el paràmetre val 0
     */
    public static void nomMetode(int param) throws NumberFormatException{
        if(param==0) throw new NumberFormatException();

        IO.println("el paràmetre val "+param);

    }

    /**
     * Mostra el valor del paràmetre
     * @param param
     * @throws NullPointerException si el paràmetre val 0
     * @throws ArrayIndexOutOfBoundsException si el paràmetre val 1
     */
    public static void nomMetode2(int param) throws NullPointerException, ArrayIndexOutOfBoundsException{
        if(param==0) throw new NullPointerException();
        if(param==1) throw new ArrayIndexOutOfBoundsException();

        IO.println("el paràmetre val "+param);

    }


    static void main() {
        try{
            nomMetode(10);
            nomMetode2(0);
        }catch(NumberFormatException | NullPointerException ex){
            IO.println("El paràmetre valia 0!!");
        }catch(ArrayIndexOutOfBoundsException ex){
            IO.println("El paràmetre valia 1!!");
        }
    }

}
