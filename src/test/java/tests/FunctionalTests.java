package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.busquedaProductos;
import pages.homePage;
import pages.loginPage;
import pages.productPage;


public class FunctionalTests extends BaseTest {

    @Test
    public void liverpoolProducts() throws InterruptedException {

        String url = driver.getCurrentUrl();
        homePage homePage = new homePage(driver);
        loginPage loginPage = new loginPage(driver);
        productPage productPage = new productPage(driver);
        busquedaProductos busquedaProductos = new busquedaProductos(driver);

        Assert.assertTrue(url.contains("liverpool"), "La pagina no cargo correctamente");
        System.out.println("La pagina cargo correctamente");

        //Login
        //loginPage.login("Prueba102@correo.com", "12345");
        //System.out.println("Login ejecutado");
        //loginPage.clickLogo();

        //Buscar Botas Hombre
        homePage.clickCategorias();
        homePage.mouseOver();
        homePage.clickBotas();

        //Seleccionar Productos (Bota, Mocasine, Locion)
        productPage.selectProductsAll();

        //Busqueda de productos
        String[] productList = {
                "computadora lenovo",
                "pantalla sony",
                "xbox series x"
        };

        for (String productName : productList) {
            busquedaProductos.searchProductOnProduct(productName);
            busquedaProductos.addProductsCart();
        }
        System.out.println("Productos Agregados al Carrito!");
        busquedaProductos.buttonClose();
        busquedaProductos.buyNowCart();
        System.out.println("Se finalizo compra! ");

    }

}

