package padroesestruturais.proxy;

public class Usuario {

    private String login;
    private String senha;
    private boolean administrador;

    public Usuario(String login, String senha, boolean administrador) {
        this.login = login;
        this.senha = senha;
        this.administrador = administrador;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isAdministrador() {
        return administrador;
    }
}
