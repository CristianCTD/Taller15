public class MainUsuario {
    public static void main(String[] args) {
        Usuario u = new Usuario("admin", "1234");
        Autenticacion auth = new Autenticacion();

        if (auth.autenticar(u, "1234"))
            System.out.println("Autenticación exitosa");
        else
            System.out.println("Credenciales incorrectas");
    }
}
