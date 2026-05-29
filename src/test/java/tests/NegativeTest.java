package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.homePage;

public class NegativeTest extends BaseTest {
    @Test
    public void invalidProductSearchTest() {

        homePage homePage = new homePage(driver);

        homePage.searchProduct("xboxfake123456");

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("No se encontraron"),
                "El mensaje esperado no apareció"
        );
    }

    @Test
    public void checkoutWithoutLogin() {

        driver.get("https://www.liverpool.com.mx/tienda/cart");

        Assert.assertTrue(driver.getCurrentUrl().contains("login") || driver.getPageSource().contains("Iniciar sesión")
        );
    }
}

