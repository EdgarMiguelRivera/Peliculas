public class Main {
    public static void main(String[] args) {
        Peliculas Avatar = new Peliculas();

        Avatar.nombre = "Avatar";
        Avatar.genero = "Amarillo";
        Avatar.ano = "2026";
        Avatar.director = "Carlos";
        Avatar.duracion = "1:50";

        Avatar.mostrarInfo();

        Peliculas PiratasdelCaribe = new Peliculas();


        PiratasdelCaribe.nombre = "PiratasdelCaribe";
        PiratasdelCaribe.genero = "Amarillo";
        PiratasdelCaribe.ano = "2026";
        PiratasdelCaribe.director = "Carlos";
        PiratasdelCaribe.duracion = "1:50";
        PiratasdelCaribe.nombre = "Avatar";

        PiratasdelCaribe.mostrarInfo();

        Peliculas Hulk = new Peliculas();

        Hulk.nombre = "Hulk";
        Hulk.genero = "Amarillo";
        Hulk.ano = "2026";
        Hulk.director = "Carlos";
        Hulk.duracion = "1:50";

        Hulk.mostrarInfo();


    }
}
