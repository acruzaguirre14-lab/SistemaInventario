// Clase derivada que representa productos de ropa.
// Utiliza herencia desde la clase Producto.

public class Ropa extends Producto {


    private String talla;


    public Ropa(String codigo,
                String nombre,
                double precio,
                int cantidad,
                String talla){

        super(codigo,nombre,precio,cantidad);

        this.talla = talla;

    }


    // Implementación del metodo abstracto.
    // Aplica un descuento del 10% al precio.

    @Override
    public double calcularPrecio(){

        return precio * 0.90;

    }


    @Override
    public void mostrarInformacion(){

        super.mostrarInformacion();

        System.out.println("Talla: " + talla);
        System.out.println("Precio Final: $" + calcularPrecio());

    }

}