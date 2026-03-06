public class Main{
    public static void main(String[] args) {
        PedirDatos pd = new PedirDatos();

        System.out.println("Bienvenido a Diablo, selecciona tu operación: ");
        System.out.println("1.Crear mago \n 2.Crear guerrero \n 3.Mostrar total de personajes");
         
        int opcion = pd.pedirEntero("Seleccionar una opción: ");
        
        if (opcion == 1){

            String nombre = pd.pedirCadna("Nombre");
            int edad = pd.pedirEntero("Edad");
            String raza = pd.pedirCadna("Raza");
            int nivel = pd.pedirEntero("Nivel");
            String tipoMagia = pd.pedirCadna("Tipo de magia");
            int mana = pd.pedirEntero("Mana");

            Maga mago = new Maga(nombre, edad, raza, nivel, tipoMagia, mana);

            mago.mostrarInfo();
            mago.Saludar();
            mago.lanzarHechizo();
            mago.mostrarMana();

        } else if (opcion == 2) {

            String nombre = pd.pedirCadna("Nombre");
            int edad = pd.pedirEntero("Edad");
            String raza = pd.pedirCadna("Raza");
            int nivel = pd.pedirEntero("Nivel");
            String arma = pd.pedirCadna("Arma");
            int fuerza = pd.pedirEntero("Fuerza");

            Guerrero guerrero = new Guerrero(nombre, edad, raza, nivel, arma, fuerza);

            guerrero.mostrarInfo();
            guerrero.Saludar();
            guerrero.atacar();
            guerrero.entrenarFuerza();
            guerrero.mostrarFuerza();

        } else if (opcion == 3) {

            System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);

        } else {
            System.out.println("Opción no válida");
        }
    }
}
    