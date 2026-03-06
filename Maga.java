public class Maga extends Personaje{
    protected String tipoMagia; 
    protected int mana; 

    public Maga(String nombre, int edad, String raza, int nivel, String tipoMagia, int mana){
        super(nombre, edad, raza, nivel); 
        this.tipoMagia = tipoMagia; 
        this.mana = mana; 
    }

    public void lanzarHechizo(){
        System.out.println("El mago"+getNombre()+"lanza un hechizo de tipo"+tipoMagia+"y resta 10 de mana");
        mana -= 10; 
    }

    public void mostrarMana(){
        System.out.println("Mana actual: "+mana);
    }

    public void recargarMana(){
        mana += 20; 
    }


}