package com.qa.tests.login;

import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;
import com.qa.utils.ApiUtils;
import com.qa.utils.ConfigReader;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Owner("QA Team")
@Feature("Autenticação")
public class LoginTest extends BaseTest {

    private static String adminEmail;

    @BeforeAll
    public static void criarUsuarioAdmin() {

        adminEmail = ApiUtils.generateUniqueEmail();

        ApiUtils.createUser(
                "Admin Teste",
                adminEmail,
                ConfigReader.getTestPassword(),
                true
        );
    }

    @Test
    @DisplayName("CT001 - Login válido")
    @Story("Login com credenciais válidas")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Usuário admin realiza login com credenciais válidas e deve ser redirecionado para /admin/home")
    public void ct001_loginValido() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAndWaitForRedirect(adminEmail, ConfigReader.getTestPassword());

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("/admin/home"),
                "Usuário admin não foi redirecionado para /admin/home"
        );
    }

    @Test
    @DisplayName("CT002 - Login inválido")
    @Story("Login com credenciais inválidas")
    @Severity(SeverityLevel.NORMAL)
    @Description("Usuário tenta login com credenciais incorretas e deve ver alerta de erro")
    public void ct002_loginInvalido() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("email.invalido@qa.com.br", "senhaerrada");

        Assertions.assertTrue(
                loginPage.isErrorAlertDisplayed(),
                "Alerta de erro não foi exibido para credenciais inválidas"
        );
    }
}