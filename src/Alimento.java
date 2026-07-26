// Clase derivada que representa productos alimenticios.
// Hereda las características de la clase Producto.

public class Alimento extends Producto {


    private String fechaCaducidad;


    public Alimento(String codigo,
                    String nombre,
                    double precio,
                    int cantidad,
                    String fechaCaducidad){

        super(codigo,nombre,precio,cantidad);

        this.fechaCaducidad = fechaCaducidad;

    }


    // Implementación del metodo abstracto.
    // Mantiene el precio original del alimento.

    @Override
    public double calcularPrecio(){

        return precio;

    }


    @Override
    public void mostrarInformacion(){

        super.mostrarInformacion();

        System.out.println("Caducidad: " + fechaCaducidad);
        System.out.println("Precio Final: $" + calcularPrecio());

    }

}
