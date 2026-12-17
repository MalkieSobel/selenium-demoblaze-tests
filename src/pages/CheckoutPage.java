package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    By name=By.id("name");
    By country=By.id("country");
    By city=By.id("city");
    By card=By.id("card");
    By month=By.id("month");
    By year=By.id("year");
    By purchase=By.cssSelector("#orderModal .btn-primary");

    public CheckoutPage(WebDriver driver){ this.driver=driver; }

    public void fillForm(){
        driver.findElement(name).sendKeys("Test User");
        driver.findElement(country).sendKeys("Israel");
        driver.findElement(city).sendKeys("Jerusalem");
        driver.findElement(card).sendKeys("1111222233334444");
        driver.findElement(month).sendKeys("10");
        driver.findElement(year).sendKeys("2027");
    }

    public void submit(){ driver.findElement(purchase).click(); }
}
