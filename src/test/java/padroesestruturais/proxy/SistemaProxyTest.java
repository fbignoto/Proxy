package padroesestruturais.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SistemaProxyTest {

    private SistemaProxy proxy;
    private Usuario usuarioComum;
    private Usuario administrador;

    @BeforeEach
    void preparar() {
        proxy = new SistemaProxy();
        usuarioComum = new Usuario("joao", "senha123", false);
        administrador = new Usuario("admin", "admin456", true);
        proxy.cadastrarUsuario(usuarioComum);
        proxy.cadastrarUsuario(administrador);
    }

    @Test
    void deveFazerLoginComCredenciaisValidas() {
        boolean resultado = proxy.fazerLogin("joao", "senha123");

        assertTrue(resultado);
        assertTrue(proxy.isLogado());
    }

    @Test
    void deveRecusarLoginComSenhaErrada() {
        boolean resultado = proxy.fazerLogin("joao", "senhaerrada");

        assertFalse(resultado);
        assertFalse(proxy.isLogado());
    }

    @Test
    void deveRecusarLoginComUsuarioInexistente() {
        boolean resultado = proxy.fazerLogin("inexistente", "qualquer");

        assertFalse(resultado);
        assertFalse(proxy.isLogado());
    }

    @Test
    void deveAcessarDadosAposLogin() {
        proxy.fazerLogin("joao", "senha123");
        String dados = proxy.acessarDados("financeiro");

        assertNotNull(dados);
        assertTrue(dados.contains("financeiro"));
    }

    @Test
    void deveLancarExcecaoAoAcessarDadosSemLogin() {
        assertThrows(AcessoNegadoException.class, () ->
                proxy.acessarDados("financeiro")
        );
    }

    @Test
    void deveLancarExcecaoAoRealizarOperacaoSemLogin() {
        assertThrows(AcessoNegadoException.class, () ->
                proxy.realizarOperacao("dados", "exclusao")
        );
    }

    @Test
    void deveLancarExcecaoAoRealizarOperacaoSemPrivilegio() {
        proxy.fazerLogin("joao", "senha123");

        assertThrows(AcessoNegadoException.class, () ->
                proxy.realizarOperacao("dados", "exclusao")
        );
    }

    @Test
    void devePermitirOperacaoParaAdministrador() {
        proxy.fazerLogin("admin", "admin456");
        String resultado = proxy.realizarOperacao("dados", "exclusao");

        assertNotNull(resultado);
        assertTrue(resultado.contains("admin"));
        assertTrue(resultado.contains("exclusao"));
    }

    @Test
    void deveNegarAcessoAposFazerLogout() {
        proxy.fazerLogin("joao", "senha123");
        proxy.fazerLogout();

        assertFalse(proxy.isLogado());
        assertThrows(AcessoNegadoException.class, () ->
                proxy.acessarDados("dados")
        );
    }
}
