// Clase abstracta que representa un producto genérico.
// Contiene los atributos comunes que tendrán todos los productos.
// No puede crear objetos directamente y sirve como clase base.

public abstract class Producto implements Vendible {

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;


    public Producto(String codigo,
                    String nombre,
                    double precio,
                    int cantidad) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;

    }


    // Metodo que muestra la información general del producto.
    // Las clases hijas pueden reutilizarlo mediante super.

    public void mostrarInformacion(){

        System.out.println("-----------------------------");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);

    }

}
