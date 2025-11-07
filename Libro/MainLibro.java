public class MainLibro {
    public static void main(String[] args) {
        Libro libro = new Libro("Cien años de soledad", "García Márquez");
        new ReporteLibro().generarReporte(libro);
        new LibroRepositorio().guardar(libro);
    }
}
