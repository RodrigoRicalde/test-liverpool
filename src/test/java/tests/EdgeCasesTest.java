package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.homePage;
import pages.loginPage;

public class EdgeCasesTest extends BaseTest {

    @Test
    public void soldOutProductTest() {

        loginPage loginPage = new loginPage(driver);

        homePage homePage = new homePage(driver);

        loginPage.login("prueba101@correo.com", "Password1234"
        );

        // Producto agotado
        homePage.searchProduct("xbox");

        boolean isSoldOut = driver.getPageSource().toLowerCase().contains("agotado");

        Assert.assertTrue(isSoldOut || driver.getPageSource().contains("Agregar a bolsa"), "No hay producto");
    }

    @Test
    public void emptyCartCheckout() {

        driver.get("https://www.liverpool.com.mx/tienda/cart");

        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("carrito vacío")
                || driver.getPageSource().toLowerCase().contains("no tienes productos"), "No se detectó carrito vacío");
    }
}
