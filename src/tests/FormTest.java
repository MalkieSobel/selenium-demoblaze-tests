package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class FormTest extends BaseTest {

    @Test
    public void formSubmitTest() throws Exception {
        HomePage home = new HomePage(driver);
        CategoryPage cat = new CategoryPage(driver);
        ProductPage prod = new ProductPage(driver);
        CartPage cart = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        home.goToPhones();
        cat.openFirstProduct();
        prod.addToCart();
        driver.switchTo().alert().accept();

        cart.openCart();
        Thread.sleep(1200);

        cart.clickPlaceOrder();
        Thread.sleep(800);

        checkout.fillForm();
        checkout.submit();

        Thread.sleep(1500);

        String text = driver.findElement(By.cssSelector(".sweet-alert")).getText().toLowerCase();
        Assert.assertTrue(text.contains("thank you"));
    }
}
