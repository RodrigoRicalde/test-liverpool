package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class homePage {

    private WebDriver driver;

    public homePage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By searchBox = By.cssSelector("input[data-testid='blt26617d4f2e17657d-header-search-input']");
    private final By buttonCategorias = By.cssSelector("button[data-testid='blt26617d4f2e17657d-header-button-category']");
    private final By labelHombre = By.cssSelector("span[data-testid='blt26617d4f2e17657d-header-menu-categories-menu-category-item--label']");
    private final By labelBotas = By.xpath("//span[text()='Botas']");

    //Actions

    public void searchProduct(String searchText) {
        driver.findElement(searchBox).sendKeys(searchText);
    }

    public void clickCategorias() {
        driver.findElement(buttonCategorias).click();
    }

    public void mouseOver() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement hombre = wait.until(ExpectedConditions.visibilityOfElementLocated(labelHombre));
        Actions actions = new Actions(driver);
        //actions.moveToElement(hombre).perform();
        actions.moveToElement(hombre, 100, 35).perform();

    }

    public void clickBotas() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement Botas = wait.until(ExpectedConditions.visibilityOfElementLocated(labelBotas));
        driver.findElement(labelBotas).click();
    }


}
