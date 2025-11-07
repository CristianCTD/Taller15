public class Precio {
    public double calcularPrecioConIVA(Producto producto) {
        return producto.getPrecio() * 0.19;
    }
}
