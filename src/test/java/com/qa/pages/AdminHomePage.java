package com.qa.pages;

import com.qa.base.BasePage;
import com.qa.utils.ConfigReader;
import com.qa.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminHomePage extends BasePage {

    public AdminHomePage(WebDriver driver) {

        super(driver);
    }

    private final By logoutButton =
            By.cssSelector("[data-testid='logout']");

    private final By listarProdutosLink =
            By.cssSelector("[data-testid='listarProdutos']");

    private final By listarUsuariosLink =
            By.cssSelector("[data-testid='listarUsuarios']");

    private final By cadastrarUsuariosLink =
            By.cssSelector("[data-testid='cadastrarUsuarios']");

    @Step("Realizar logout")
    public void logout() {

        WaitUtils.waitClickable(driver, logoutButton);
        click(logoutButton);
    }

    @Step("Navegar para Cadastro de Produtos")
    public void irParaCadastroProdutos() {

        String origin = ConfigReader.getBaseUrl().replaceAll("/login$", "");
        driver.navigate().to(origin + "/admin/cadastrarprodutos");
    }

    @Step("Navegar para Listagem de Produtos")
    public void irParaListarProdutos() {

        click(listarProdutosLink);
    }

    @Step("Navegar para Listagem de Usuários")
    public void irParaListarUsuarios() {

        click(listarUsuariosLink);
    }

    @Step("Navegar para Cadastro de Usuários")
    public void irParaCadastroUsuarios() {

        click(cadastrarUsuariosLink);
    }
}
