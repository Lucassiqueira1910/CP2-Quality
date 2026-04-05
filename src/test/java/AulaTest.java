import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class AulaTest {
    //CENÁRIO DE SUCESSO - 1: Login
    @Test
    public void loginTeste() {
        //dado: que esteja na  página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        //quando: inserido dados de usuário e senha válidos
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //então: deverá ser redirecionado para a página https://www.saucedemo.com/inventory.html
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();
        //driver.quit();
    }
    //CENÁRIO DE EXCESSÃO - 1: Login com senha incorreta
    @Test
    public void loginSenhaIncorreta() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("qualquercoisa");
        driver.findElement(By.id("login-button")).click();

        String erro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(erro.contains("Username and password do not match"));
    }

    //CENÁRIO DE EXCESSÃO - 2: Login com usuário inexistente
    @Test
    public void loginUsuarioInvalido() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("usuario_falso");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String erro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(erro.contains("Username and password do not match"));

    }

    //CENÁRIO DE EXCESSÃO - 3: Login com campos vazios
    @Test
    public void loginCamposVazios() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("login-button")).click();

        String erro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(erro.contains("Username is required"));

    }
}
