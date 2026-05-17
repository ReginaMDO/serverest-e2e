package com.qa.pages;

import com.qa.base.BasePage;
import com.qa.utils.ConfigReader;
import com.qa.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }

    private final By emailInput =
            By.cssSelector("[data-testid='email']");

    private final By senhaInput =
            By.cssSelector("[data-testid='senha']");

    private final By entrarButton =
            By.cssSelector("[data-testid='entrar']");

    private final By errorAlert =
            By.cssSelector(".alert.alert-secondary");

    @Step("Realizar login com email: {email}")
    public void login(String email, String senha) {

        log.debug("Realizando login com: {}", email);

        write(emailInput, email);
        write(senhaInput, senha);
        click(entrarButton);
    }

    @Step("Realizar login e aguardar redirecionamento: {email}")
    public void loginAndWaitForRedirect(String email, String senha) {

        login(email, senha);

        WaitUtils.waitForUrlContains(driver, "/home");
    }

    @Step("Navegar para página de cadastro de usuário")
    public void clickCadastrarUsuario() {

        String origin = ConfigReader.getBaseUrl().replaceAll("/login$", "");

        driver.navigate().to(origin + "/cadastrarusuarios");
    }

    @Step("Verificar exibição do alerta de erro")
    public boolean isErrorAlertDisplayed() {

        WaitUtils.waitElement(driver, errorAlert);

        return !driver.findElements(errorAlert).isEmpty();
    }

    public String getErrorMessage() {

        WaitUtils.waitElement(driver, errorAlert);

        return getText(errorAlert);
    }
}
