public class Autenticacion {
    public boolean autenticar(Usuario user, String pass) {
        return user.getPassword().equals(pass);
    }
}
