package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        // En Selenium > 4.6.0, no es necesario usar System.setProperty ni WebDriverManager
        // Selenium Manager se encarga de descargar el driver correcto (como chromedriver).
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Vamos a la página de login (la URL de la práctica típicamente es saucedemo)
        driver.get("https://www.saucedemo.com/");
        
        loginPage = new LoginPage(driver);
    }

    @AfterEach
    public void tearDown() {
        // Cerramos el navegador tras cada test
        if (driver != null) {
            driver.quit();
        }
    }

    // Parte 2: Completa el test de login correcto
    @Test
    void loginCorrecto() throws InterruptedException {
        // Parte 5: se usa el método de login que simplifica el código
        // introduce un usuario válido y una contraseña válida, y pulsa el botón
        loginPage.login("standard_user", "secret_sauce");
        
        // Parte 4: Añade pausas para observar la ejecución
        Thread.sleep(2000); 

        // comprueba que la URL contiene la palabra "inventory"
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("inventory"), "La URL después del login debería contener 'inventory'");
    }

    // Parte 3: Crea un test de login incorrecto
    @Test
    void loginIncorrecto() throws InterruptedException {
        // Introduzcas una contraseña incorrecta y pulses el botón (usando el método simplificado)
        loginPage.login("standard_user", "contrasena_incorrecta");

        // Parte 4: Añade pausas para observar la ejecución
        Thread.sleep(2000);

        // Compruebes que aparece un mensaje de error en la página.
        // En la web de saucedemo aparece un bloque con clase "error-message-container" alertando el error.
        boolean isErrorDisplayed = driver.findElements(By.cssSelector("[data-test='error']")).size() > 0;
        assertTrue(isErrorDisplayed, "Debería aparecer un mensaje de error en la pantalla de login");
    }
}
