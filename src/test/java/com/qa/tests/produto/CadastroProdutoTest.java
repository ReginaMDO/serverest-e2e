package com.qa.tests.produto;

import com.qa.base.BaseTest;
import com.qa.pages.AdminHomePage;
import com.qa.pages.CadastroProdutoPage;
import com.qa.pages.LoginPage;
import com.qa.utils.ApiUtils;
import com.qa.utils.ConfigReader;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Owner("QA Team")
@Feature("Cadastro de Produto")
public class CadastroProdutoTest extends BaseTest {

    private static String adminEmail;

    private CadastroProdutoPage cadastroProdutoPage;

    @BeforeAll
    public static void criarAdminParaTeste() {

        adminEmail = ApiUtils.generateUniqueEmail();

        ApiUtils.createUser(
                "Admin Produto",
                adminEmail,
                ConfigReader.getTestPassword(),
                true
        );
    }

    @BeforeEach
    public void fazerLoginENavegar() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAndWaitForRedirect(adminEmail, ConfigReader.getTestPassword());

        AdminHomePage adminHomePage = new AdminHomePage(driver);
        adminHomePage.irParaCadastroProdutos();

        cadastroProdutoPage = new CadastroProdutoPage(driver);
    }

    @Test
    @DisplayName("CT005 - Cadastro produto")
    @Story("Cadastro de produto com dados válidos")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Admin preenche o formulário de produto com dados válidos e deve ver alerta de sucesso")
    public void ct005_cadastroProdutoSucesso() {

        String nomeProduto = "Produto Teste "
                + DateTimeFormatter.ofPattern("HHmmss").format(LocalDateTime.now());

        cadastroProdutoPage.cadastrar(
                nomeProduto,
                "99",
                "Produto criado em teste automatizado",
                "10"
        );

        Assertions.assertTrue(
                cadastroProdutoPage.isSuccessAlertDisplayed(),
                "Produto não foi cadastrado: app não redirecionou para a lista de produtos"
        );
    }
}
