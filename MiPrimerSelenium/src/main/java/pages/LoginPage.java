package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Localizadores de los elementos basados en la página (ej. saucedemo.com)
    private By userField = By.id("user-name");
    private By passField = By.id("password");
    private By loginBtn = By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void ingresarUsuario(String user) {
        // escribe el usuario en el campo correspondiente
        driver.findElement(userField).sendKeys(user);
    }

    public void ingresarPassword(String pass) {
        // escribe la contraseña en el campo correspondiente
        driver.findElement(passField).sendKeys(pass);
    }

    public void clickLogin() {
        // pulsa el botón de login
        driver.findElement(loginBtn).click();
    }

    // Parte 5: Mejora el diseño
    // Crea un método en la clase LoginPage que realice todo el proceso de login:
    /**
     * Realiza el proceso de login completo.
     *
     * @param user el nombre de usuario
     * @param pass la contraseña
     */
    public void login(String user, String pass) {
        this.ingresarUsuario(user);
        this.ingresarPassword(pass);
        this.clickLogin();
    }
}
