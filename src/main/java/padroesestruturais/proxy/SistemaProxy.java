package padroesestruturais.proxy;

import java.util.HashMap;
import java.util.Map;

public class SistemaProxy implements ISistema {

    private SistemaReal sistemaReal;
    private Map<String, Usuario> usuariosCadastrados = new HashMap<>();
    private Usuario usuarioLogado;

    public void cadastrarUsuario(Usuario usuario) {
        usuariosCadastrados.put(usuario.getLogin(), usuario);
    }

    public boolean fazerLogin(String login, String senha) {
        Usuario usuario = usuariosCadastrados.get(login);
        if (usuario != null && usuario.getSenha().equals(senha)) {
            this.usuarioLogado = usuario;
            return true;
        }
        return false;
    }

    public void fazerLogout() {
        this.usuarioLogado = null;
    }

    public boolean isLogado() {
        return usuarioLogado != null;
    }

    @Override
    public String acessarDados(String dados) {
        if (usuarioLogado == null) {
            throw new AcessoNegadoException("Acesso negado: usuario nao autenticado");
        }
        if (sistemaReal == null) {
            sistemaReal = new SistemaReal();
        }
        return sistemaReal.acessarDados(dados);
    }

    @Override
    public String realizarOperacao(String dados, String operacao) {
        if (usuarioLogado == null) {
            throw new AcessoNegadoException("Acesso negado: usuario nao autenticado");
        }
        if (!usuarioLogado.isAdministrador()) {
            throw new AcessoNegadoException("Acesso negado: operacao requer privilegio de administrador");
        }
        if (sistemaReal == null) {
            sistemaReal = new SistemaReal();
        }
        return sistemaReal.realizarOperacao(usuarioLogado.getLogin(), operacao);
    }
}
