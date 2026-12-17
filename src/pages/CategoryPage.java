package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryPage {

    WebDriver driver;
    By firstProduct = By.cssSelector(".hrefch");

    public CategoryPage(WebDriver driver){ this.driver=driver; }

    public void openFirstProduct(){
        driver.findElements(firstProduct).get(0).click();
    }
}
