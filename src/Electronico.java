// Clase derivada que representa productos electrónicos.
// Hereda atributos y métodos de la clase Producto.

public class Electronico extends Producto {

    private int garantia;


    public Electronico(String codigo,
                       String nombre,
                       double precio,
                       int cantidad,
                       int garantia){

        super(codigo,nombre,precio,cantidad);

        this.garantia = garantia;

    }


    // Implementación del metodo abstracto.
    // Calcula el precio agregando el IVA correspondiente.

    @Override
    public double calcularPrecio(){

        return precio * 1.16;

    }


    @Override
    public void mostrarInformacion(){

        super.mostrarInformacion();

        System.out.println("Garantía: " + garantia + " meses");
        System.out.println("Precio Final: $" + calcularPrecio());

    }

}
