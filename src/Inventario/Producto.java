package Inventario;
public class Producto {
    private String nombre;
    private int stock;

    public Producto(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
    }

    public String getNombre() {

        return nombre;
    }

    public int getStock() {

        return stock;
    }

    public void actualizarStockProducto(int cantidad, String tipo) {
    if (tipo.equals("salida")) {
        stock -= cantidad;
    } else {
        stock += cantidad;
    }
}

    public String toString() {
        return "Producto: " + nombre + " | Stock: " + stock;
    }
}