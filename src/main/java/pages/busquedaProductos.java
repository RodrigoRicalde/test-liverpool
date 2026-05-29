package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class busquedaProductos {
    private WebDriver driver;
    String homeUrl = "https://www.liverpool.com.mx/tienda/home";

    public busquedaProductos(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By searchBox = By.cssSelector("input[data-testid='blt26617d4f2e17657d-header-search-input']");
    private final By searchBox2 = By.id("mainSearchbar");
    private final By producto1 = By.id("img_0");
    private final By addCart = By.id("opc_pdp_addCartButton");
    private final By buyNow = By.xpath("//div[@name='toBuyBottom']//button[normalize-space()='Comprar']");
    private final By buttonBag = By.xpath("//span[contains(@class, 'material-icons-outlined') and text()='shopping_bag']");
    private final By buyBag = By.xpath("//button[@class='a-btn a-btn--primary a-product__buttonBuy']");
    private final By btnClose = By.cssSelector("button.complementaryService-modal__buttons__conatiner__items");
    private final By imgLogo = By.cssSelector("img.header_logo.liverpool");

    //Actions
    public void addProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement product1 = wait.until(ExpectedConditions.visibilityOfElementLocated(producto1));
        driver.findElement(producto1).click();
    }

    public void addCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(addCart));
        driver.findElement(addCart).click();
    }

    public void searchProductOnProduct(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchOnProduct = wait.until(ExpectedConditions.elementToBeClickable(addCart));
        driver.findElement(searchBox2).clear();
        driver.findElement(searchBox2).sendKeys(productName);
        driver.findElement(searchBox2).sendKeys(Keys.ENTER);
    }

    public void buttonClose() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(btnClose));
        driver.findElement(btnClose).click();
    }

    public void buyNowCart() {
        driver.get(homeUrl);
        driver.findElement(buttonBag).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(buyNow));
        driver.findElement(buyNow).click();
        driver.findElement(imgLogo).click();


    }

    public void addProductsCart() {
        addProduct();
        addCart();
    }

}
