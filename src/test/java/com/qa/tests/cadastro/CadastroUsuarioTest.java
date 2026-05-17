package com.qa.tests.cadastro;

import com.qa.base.BaseTest;
import com.qa.pages.CadastroUsuarioPage;
import com.qa.pages.LoginPage;
import com.qa.utils.ApiUtils;
import com.qa.utils.ConfigReader;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Owner("QA Team")
@Feature("Cadastro de Usuário")
public class CadastroUsuarioTest extends BaseTest {

    private static String emailExistente;

    @BeforeAll
    public static void criarUsuarioExistente() {

        emailExistente = ApiUtils.generateUniqueEmail();

        ApiUtils.createUser(
                "Usuário Existente",
                emailExistente,
                ConfigReader.getTestPassword(),
                false
        );
    }

    @Test
    @DisplayName("CT003 - Cadastro usuário sucesso")
    @Story("Cadastro com dados válidos")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Usuário preenche o formulário com dados únicos e deve ver alerta de sucesso")
    public void ct003_cadastroUsuarioSucesso() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickCadastrarUsuario();

        CadastroUsuarioPage cadastroPage = new CadastroUsuarioPage(driver);

        cadastroPage.cadastrar(
                "Novo Usuário Teste",
                ApiUtils.generateUniqueEmail(),
                ConfigReader.getTestPassword()
        );

        Assertions.assertTrue(
                cadastroPage.isSuccessAlertDisplayed(),
                "Alerta de sucesso não foi exibido após cadastro válido"
        );
    }

    @Test
    @DisplayName("CT004 - Cadastro usuário email duplicado")
    @Story("Cadastro com email já existente")
    @Severity(SeverityLevel.NORMAL)
    @Description("Usuário tenta se cadastrar com email já utilizado e deve ver alerta de erro")
    public void ct004_cadastroEmailDuplicado() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickCadastrarUsuario();

        CadastroUsuarioPage cadastroPage = new CadastroUsuarioPage(driver);

        cadastroPage.cadastrar(
                "Usuário Duplicado",
                emailExistente,
                ConfigReader.getTestPassword()
        );

        Assertions.assertTrue(
                cadastroPage.isErrorAlertDisplayed(),
                "Alerta de erro não foi exibido para email duplicado"
        );
    }
}
