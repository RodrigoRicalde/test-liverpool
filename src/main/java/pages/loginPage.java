package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginPage {

    private WebDriver driver;

    public loginPage(WebDriver driver) {
        this.driver = driver;
    }

    //Liocators
    private final By loginButton = By.cssSelector("button[data-testid='blt26617d4f2e17657d-header-menu-dropdown-button']");
    private final By emailUsser = By.id("username");
    private final By passwordUsser = By.id("password");
    private final By submitButton = By.xpath("//button[@type='submit' and text()='Iniciar sesión']");
    private final By clickImg = By.cssSelector("img.header_logo.liverpool");

    //Actions
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailUsser).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordUsser).sendKeys(password);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public void clickLogo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(clickImg));
        driver.findElement(clickImg).click();
    }


    public void login(String email, String password) {

        clickLogin();
        enterEmail(email);
        enterPassword(password);
        clickSubmit();

    }

}
