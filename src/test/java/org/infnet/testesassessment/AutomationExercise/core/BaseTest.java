package org.infnet.testesassessment.AutomationExercise.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeAll
    public static void configurarDriver() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setUp() {
        ChromeOptions options = configurarChrome();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterEach
    public void fecharNavegador() {
        driver.quit();
    }

    private ChromeOptions configurarChrome() {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--lang=pt-BR");
        options.addArguments("--headless=new");
        return options;
    }
}
