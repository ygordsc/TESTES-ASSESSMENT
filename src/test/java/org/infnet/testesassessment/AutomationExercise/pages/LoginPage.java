package org.infnet.testesassessment.AutomationExercise.pages;

import org.infnet.testesassessment.AutomationExercise.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage abrir() {
        driver.get("https://automationexercise.com/login");
        return this;
    }
    public LoginPage preencherEmail(String email) {
        type(By.xpath("//input[@data-qa='login-email']"), email);
        return this;
    }
    public LoginPage preencherSenha(String senha) {
        type(By.xpath("//input[@data-qa='login-password']"), senha);
        return this;
    }
    public LoginPage submeterLogin() {
        click(By.xpath("//button[@data-qa='login-button']"));
        return this;
    }
    public String lerErro() {
        By erroMsg = By.cssSelector("form > p");
        return encontrarElemento(erroMsg).getText();
    }
}
