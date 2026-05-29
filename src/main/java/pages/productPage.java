package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class productPage {
    private WebDriver driver;
    String homeUrl = "https://www.liverpool.com.mx/tienda/home";
    WebDriverWait wait;

    public productPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By firstProduct = By.cssSelector("img[alt='Bota Negro Total para hombre']");
    private final By firstSize = By.cssSelector("button[data-skuid='1197132058']");
    private final By addCart = By.id("opc_pdp_addCartButton");
    private final By buttonCategorias = By.cssSelector("span.nav-desktop-menu-action");
    private final By labelHombre = By.xpath("//a[normalize-space()='Hombre']");
    private final By labelMocasines = By.xpath("//div[contains(@class, 'sbox-2')]//div[@class='a-thrd-catTitle']/a[text()='Mocasines de Hombre']");
    private final By secondProduct = By.cssSelector("img[alt='Mocasín Steve Madden holiday para hombre']");
    private final By secondSize = By.xpath("//button[normalize-space()='30 cm']");
    private final By labelLociones = By.xpath("//a[normalize-space()='Lociones']");
    private final By thirdProduct = By.cssSelector("img[alt='Eau de parfum Tom Ford Ombré Leather unisex']");
    private final By thirdSize = By.cssSelector("button[data-skuid='1078375503']");
    private final By message = By.xpath("//div[contains(@class, 'mdc-snackbar__label') and normalize-space()='Agregaste un producto a tu bolsa']");

    //Actions
    public void selectPrduct1() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement bota1 = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));
        driver.findElement(firstProduct).click();
        driver.findElement(firstSize).click();
        driver.findElement(addCart).click();
        driver.findElement(buttonCategorias).click();
        WebElement message1 = wait.until(ExpectedConditions.visibilityOfElementLocated(message));
    }

    public void selectPrduct2() {
        driver.findElement(labelMocasines).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement bota1 = wait.until(ExpectedConditions.visibilityOfElementLocated(secondProduct));
        driver.findElement(secondProduct).click();
        WebElement size1 = wait.until(ExpectedConditions.visibilityOfElementLocated(secondSize));
        driver.findElement(secondSize).click();
        driver.findElement(addCart).click();
        driver.findElement(buttonCategorias).click();
    }

    public void selectPrduct3() {
        driver.findElement(labelLociones).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(thirdProduct).click();
        driver.findElement(thirdSize).click();
        driver.findElement(addCart).click();
    }

    public void mouseOverP() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement hombre = wait.until(ExpectedConditions.visibilityOfElementLocated(labelHombre));
        Actions actions = new Actions(driver);
        actions.moveToElement(hombre).perform();
        actions.moveToElement(hombre, 100, 15).perform();
    }

    public void selectProductsAll() {
        selectPrduct1();
        mouseOverP();
        selectPrduct2();
        mouseOverP();
        selectPrduct3();
    }


}
