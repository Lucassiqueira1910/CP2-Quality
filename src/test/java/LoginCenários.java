import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class LoginCenários {

    @Test
    public void loginTeste() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();
        driver.quit();
    }

    @Test
    public void CamposVazio() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("login-button")).click();
        String erro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(erro.contains("Username is required"));

    }

    @Test
    public void SenhaIncorreta() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("random");
        driver.findElement(By.id("login-button")).click();
        String erro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(erro.contains("Username and password do not match"));
    }

    @Test
    public void UsuarioInvalido() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("usuario-random");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        String erro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(erro.contains("Username and password do not match"));

    }

}
