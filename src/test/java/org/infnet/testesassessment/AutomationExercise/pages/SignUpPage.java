package org.infnet.testesassessment.AutomationExercise.pages;

import org.infnet.testesassessment.AutomationExercise.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage extends BasePage {

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public SignUpPage abrir() {
        driver.get("https://automationexercise.com/login");
        return this;
    }
    public SignUpPage preencherUsuarioCadastro(String usuario) {
        type(By.xpath("//input[@data-qa='signup-name']"), usuario);
        return this;
    }
    public SignUpPage preencherEmailCadastro(String email) {
        type(By.xpath("//input[@data-qa='signup-email']"), email);
        return this;
    }
    public SignUpPage submeterUsuario() {
        click(By.xpath("//button[@data-qa='signup-button']"));
        return this;
    }
    public SignUpPage preencherSenha(String senha) {
        type(By.id("password"), senha);
        return this;
    }
    public SignUpPage preencherNome(String nome) {
        type(By.id("first_name"), nome);
        return this;
    }
    public SignUpPage preencherSobrenome(String sobrenome) {
        type(By.id("last_name"), sobrenome);
        return this;
    }
    public SignUpPage preencherEndereco(String endereco) {
        type(By.id("address1"), endereco);
        return this;
    }
    public SignUpPage preencherPais(String pais) {
        Select select = new Select(driver.findElement(By.id("country")));
        select.selectByVisibleText(pais);
        return this;
    }
    public SignUpPage preencherEstado(String estado) {
        type(By.id("state"), estado);
        return this;
    }
    public SignUpPage preencherCidade(String cidade) {
        type(By.id("city"), cidade);
        return this;
    }
    public SignUpPage preencherCep(String cep) {
        type(By.id("zipcode"), cep);
        return this;
    }
    public SignUpPage preencherTelefone(String telefone) {
        type(By.id("mobile_number"), telefone);
        return this;
    }
    public SignUpPage criarConta() {
        click(By.xpath("//button[@data-qa='create-account']"));
        return this;
    }
}
