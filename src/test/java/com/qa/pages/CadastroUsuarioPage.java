package com.qa.pages;

import com.qa.base.BasePage;
import com.qa.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CadastroUsuarioPage extends BasePage {

    public CadastroUsuarioPage(WebDriver driver) {

        super(driver);
    }

    private final By nomeInput =
            By.cssSelector("[data-testid='nome']");

    private final By emailInput =
            By.cssSelector("[data-testid='email']");

    private final By passwordInput =
            By.cssSelector("[data-testid='password']");

    private final By adminCheckbox =
            By.cssSelector("[data-testid='checkbox']");

    private final By cadastrarButton =
            By.cssSelector("[data-testid='cadastrar']");

    private final By successAlert =
            By.cssSelector(".alert.alert-primary");

    private final By errorAlert =
            By.cssSelector(".alert.alert-secondary");

    @Step("Preencher formulário de cadastro: {nome} / {email}")
    public void preencherFormulario(String nome, String email, String password) {

        write(nomeInput, nome);
        write(emailInput, email);
        write(passwordInput, password);
    }

    @Step("Marcar como administrador")
    public void marcarAdministrador() {

        click(adminCheckbox);
    }

    @Step("Submeter cadastro de usuário")
    public void clickCadastrar() {

        click(cadastrarButton);
    }

    @Step("Cadastrar usuário: {email}")
    public void cadastrar(String nome, String email, String password) {

        preencherFormulario(nome, email, password);
        clickCadastrar();
    }

    @Step("Verificar alerta de sucesso")
    public boolean isSuccessAlertDisplayed() {

        WaitUtils.waitElement(driver, successAlert);

        return !driver.findElements(successAlert).isEmpty();
    }

    @Step("Verificar alerta de erro")
    public boolean isErrorAlertDisplayed() {

        WaitUtils.waitElement(driver, errorAlert);

        return !driver.findElements(errorAlert).isEmpty();
    }

    public String getSuccessMessage() {

        WaitUtils.waitElement(driver, successAlert);

        return getText(successAlert);
    }

    public String getErrorMessage() {

        WaitUtils.waitElement(driver, errorAlert);

        return getText(errorAlert);
    }
}
