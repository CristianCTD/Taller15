public class MainProducto {
    public static void main(String[] args) {
        Producto p = new Producto("Laptop", 2000000);
        Etiqueta etiqueta = new Etiqueta();
        Precio precio = new Precio();

        etiqueta.generarEtiqueta(p);
        System.out.println("Precio con IVA: $" + precio.calcularPrecioConIVA(p));
    }
}
