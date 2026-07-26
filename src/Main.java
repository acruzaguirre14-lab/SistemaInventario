import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {


        // Ejemplo de polimorfismo.
        // Una lista de tipo Producto puede almacenar objetos
        // de diferentes clases derivadas como Electronico,
        // Alimento y Ropa.

        ArrayList<Producto> productos = new ArrayList<>();


        productos.add(new Electronico(
                "E001",
                "Laptop Lenovo",
                15000,
                10,
                24));


        productos.add(new Alimento(
                "A001",
                "Leche Entera",
                30,
                50,
                "15/08/2026"));


        productos.add(new Ropa(
                "R001",
                "Playera Deportiva",
                250,
                20,
                "M"));



        // Ejemplo de polimorfismo.
        // Aunque todos los objetos son tratados como Producto,
        // Java ejecuta el metodo correspondiente de cada clase hija.

        for(Producto producto : productos){

            producto.mostrarInformacion();

        }

    }

}