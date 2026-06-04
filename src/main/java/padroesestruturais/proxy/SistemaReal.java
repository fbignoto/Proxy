package padroesestruturais.proxy;

public class SistemaReal implements ISistema {

    @Override
    public String acessarDados(String usuario) {
        return "Dados do usuario: " + usuario;
    }

    @Override
    public String realizarOperacao(String usuario, String operacao) {
        return "Operacao [" + operacao + "] realizada por: " + usuario;
    }
}
