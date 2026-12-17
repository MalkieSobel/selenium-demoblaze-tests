package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    By phones = By.linkText("Phones");
    By laptops = By.linkText("Laptops");
    By monitors = By.linkText("Monitors");

    public HomePage(WebDriver driver){ this.driver = driver; }

    public void goToPhones(){ driver.findElement(phones).click(); }
    public void goToLaptops(){ driver.findElement(laptops).click(); }
    public void goToMonitors(){ driver.findElement(monitors).click(); }
}
