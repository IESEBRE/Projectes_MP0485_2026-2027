public class Pojo {

    //Propietats (semblant a columnes d'una taula de BBDD)
    private int propietatEntera=25;
    private float propietatReal;
    private boolean propietatBooleana;
    private String propietatCadena;

    //Mètodes de la classe --> definixen el comportament de la classe

    //Constructors --> servixen per crear objectes inicialitzats de la classe
    public Pojo(){

    }

    public Pojo(int valor){
        propietatEntera=valor;
    }

    //Accessors
    public int getPropietatEntera() {
        return propietatEntera;
    }

    public void setPropietatEntera(int propietatEntera) {
        this.propietatEntera = propietatEntera;
    }

    public float getPropietatReal() {
        return propietatReal;
    }

    public void setPropietatReal(float propietatReal) {
        this.propietatReal = propietatReal;
    }

    public boolean isPropietatBooleana() {
        return propietatBooleana;
    }

    public void setPropietatBooleana(boolean propietatBooleana) {
        this.propietatBooleana = propietatBooleana;
    }

    public String getPropietatCadena() {
        return propietatCadena;
    }

    public void setPropietatCadena(String propietatCadena) {
        this.propietatCadena = propietatCadena;
    }

    //Mètode d'instància
    public void mostroMissatge(String missatge){
        IO.println(missatge);
    }
}

class Executable{

    static void main() {

        Pojo p=new Pojo(50);

        IO.println(p.getPropietatEntera());
        IO.println(p.getPropietatReal());
        IO.println(p.isPropietatBooleana());
        IO.println(p.getPropietatCadena());

        //p.propietatBooleana=true;
        p.setPropietatBooleana(true);
        p.mostroMissatge("Hola, sóc el primer mètode de la classe");


    }

}