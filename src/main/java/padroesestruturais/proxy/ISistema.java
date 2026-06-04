package padroesestruturais.proxy;

public interface ISistema {
    String acessarDados(String usuario);
    String realizarOperacao(String usuario, String operacao);
}
