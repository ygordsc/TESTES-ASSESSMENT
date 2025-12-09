package org.infnet.testesassessment.AutomationExercise.tests;

import org.apache.commons.io.FileUtils;
import org.infnet.testesassessment.AutomationExercise.core.BaseTest;
import org.infnet.testesassessment.AutomationExercise.pages.LoginPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class LoginTest extends BaseTest {
    @Test
    public void testaLoginCorreto() {
        new LoginPage(driver)
                .abrir()
                .preencherEmail("usuarioteste@email.com")
                .preencherSenha("senha")
                .submeterLogin();

        assertThat(driver.getCurrentUrl(), is("https://automationexercise.com/"));
    }

    @Test
    public void testaLoginIncorreto() throws IOException {
        LoginPage resultado = new LoginPage(driver)
                .abrir()
                .preencherEmail("usuarioteste@email.com")
                .preencherSenha("senhaerrada")
                .submeterLogin();

        File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File("C:\\Users\\ygorc\\IdeaProjects\\TP1-TESTES\\src\\test\\java\\AutomationExercise\\screenshot-error.png"));

        assertThat(resultado.lerErro(), containsString("Your email or password is incorrect!"));
        assertThat(driver.getCurrentUrl(), is("https://automationexercise.com/login"));
    }
}
