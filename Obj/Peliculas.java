public class Peliculas {
    public String nombre;
    public String genero;
    public String ano;
    public String director;
    public String duracion;

    public void mostrarInfo() {
        System.out.println("El nombre es " + nombre);
        System.out.println("El genero es "+genero);
        System.out.println("El año es "+ano);
        System.out.println("El director es "+director);
        System.out.println("La duracion es "+duracion);
    }
}