package com.qa.pages;

import com.qa.base.BasePage;
import com.qa.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CadastroProdutoPage extends BasePage {

    public CadastroProdutoPage(WebDriver driver) {

        super(driver);
    }

    private final By nomeInput =
            By.cssSelector("[data-testid='nome']");

    private final By precoInput =
            By.cssSelector("[data-testid='preco']");

    private final By descricaoInput =
            By.cssSelector("[data-testid='descricao']");

    private final By quantidadeInput =
            By.cssSelector("[data-testid='quantity']");

    private final By cadastrarButton =
            By.cssSelector("[data-testid='cadastarProdutos']");

    private final By successAlert =
            By.cssSelector(".alert.alert-primary");

    private final By errorAlert =
            By.cssSelector(".alert.alert-secondary");

    @Step("Preencher formulário do produto: {nome}")
    public void preencherFormulario(
            String nome,
            String preco,
            String descricao,
            String quantidade
    ) {

        write(nomeInput, nome);
        write(precoInput, preco);
        write(descricaoInput, descricao);
        write(quantidadeInput, quantidade);
    }

    @Step("Submeter cadastro de produto")
    public void clickCadastrar() {

        click(cadastrarButton);
    }

    @Step("Cadastrar produto: {nome}")
    public void cadastrar(
            String nome,
            String preco,
            String descricao,
            String quantidade
    ) {

        preencherFormulario(nome, preco, descricao, quantidade);
        clickCadastrar();
    }

    @Step("Verificar cadastro bem-sucedido")
    public boolean isSuccessAlertDisplayed() {

        WaitUtils.waitForUrlContains(driver, "listarprodutos");

        return driver.getCurrentUrl().contains("listarprodutos");
    }

    public boolean isErrorAlertDisplayed() {

        WaitUtils.waitElement(driver, errorAlert);

        return !driver.findElements(errorAlert).isEmpty();
    }

    public String getSuccessMessage() {

        WaitUtils.waitElement(driver, successAlert);

        return getText(successAlert);
    }
}
