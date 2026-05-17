package com.qa.tests.logout;

import com.qa.base.BaseTest;
import com.qa.pages.AdminHomePage;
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
public class LogoutTest extends BaseTest {

    private static String adminEmail;

    @BeforeAll
    public static void criarAdminParaTeste() {

        adminEmail = ApiUtils.generateUniqueEmail();

        ApiUtils.createUser(
                "Admin Logout",
                adminEmail,
                ConfigReader.getTestPassword(),
                true
        );
    }

    @Test
    @DisplayName("CT006 - Logout")
    @Story("Logout de usuário autenticado")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Usuário admin autenticado realiza logout e deve ser redirecionado para a página de login")
    public void ct006_logoutSucesso() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAndWaitForRedirect(adminEmail, ConfigReader.getTestPassword());

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("/admin/home"),
                "Pré-condição falhou: usuário não chegou em /admin/home"
        );

        AdminHomePage adminHomePage = new AdminHomePage(driver);
        adminHomePage.logout();

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "Usuário não foi redirecionado para a página de login após logout"
        );
    }
}
