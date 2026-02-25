public class Perro extends Animal {
    protected Sting raza;

    public Perro(String nombre, int edad, String raza){
        super (nombre, edad);
        this.raza = raza;
    }
    public void hacerSonido(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad" + edad);
        System.out.println("Raza" + raza);
        System.out.println("El perro ladra");
    }
}