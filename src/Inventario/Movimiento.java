package Inventario;

public class Movimiento {
    private int cantidad;
    private String tipo;
    private String fecha;
    private Producto producto;

    public Movimiento(int cantidad, String tipo, String fecha, Producto producto) {
        this.cantidad = cantidad;
        this.tipo = tipo;
        this.fecha = fecha;
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getTipo() {
        return tipo;
    }

    public String getFecha() {
        return fecha;
    }

    public Producto getProducto() {
        return producto;
    }

    public String toString() {
        return "[" + tipo.toUpperCase() + "] Producto: " + producto.getNombre() +
               " | Cantidad: " + cantidad + " | Fecha: " + fecha;
    }
}