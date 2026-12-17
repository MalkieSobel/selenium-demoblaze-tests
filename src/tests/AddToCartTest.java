package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class AddToCartTest extends BaseTest {

    @Test
    public void addItemsTest() throws Exception {
        HomePage home = new HomePage(driver);
        CategoryPage cat = new CategoryPage(driver);
        ProductPage prod = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        // Phones x2
        home.goToPhones();
        cat.openFirstProduct();
        prod.addToCart();
        driver.switchTo().alert().accept();
        prod.addToCart();
        driver.switchTo().alert().accept();
        driver.navigate().back();

        // Laptop
        home.goToLaptops();
        cat.openFirstProduct();
        prod.addToCart();
        driver.switchTo().alert().accept();
        driver.navigate().back();

        // Monitor
        home.goToMonitors();
        cat.openFirstProduct();
        prod.addToCart();
        driver.switchTo().alert().accept();

        cart.openCart();
        Thread.sleep(1500);

        Assert.assertEquals(cart.getRowCount(), 4);
        Assert.assertEquals(cart.getSumPrices(), cart.getDisplayedTotal());

        cart.exportExcel("cart.xlsx");
    }
}
