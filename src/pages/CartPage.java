package pages;

import org.openqa.selenium.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class CartPage {

    WebDriver driver;

    By cartMenu = By.id("cartur");
    By placeOrder = By.cssSelector(".btn.btn-success");
    By rows = By.cssSelector("#tbodyid tr");
    By priceCells = By.cssSelector("#tbodyid tr td:nth-child(3)");
    By total = By.id("totalp");

    public CartPage(WebDriver driver){ this.driver=driver; }

    public void openCart(){ driver.findElement(cartMenu).click(); }
    public void clickPlaceOrder(){ driver.findElement(placeOrder).click(); }

    public int getRowCount(){ return driver.findElements(rows).size(); }

    public int getSumPrices(){
        int sum=0;
        for (WebElement e: driver.findElements(priceCells)){
            sum += Integer.parseInt(e.getText().trim());
        }
        return sum;
    }

    public int getDisplayedTotal(){
        return Integer.parseInt(driver.findElement(total).getText().trim());
    }

    public void exportExcel(String path) throws Exception {
        List<WebElement> cartRows = driver.findElements(rows);
        Workbook wb = new XSSFWorkbook();
        Sheet s = wb.createSheet("Cart");
        Row header = s.createRow(0);
        header.createCell(0).setCellValue("Product");
        header.createCell(1).setCellValue("Price");

        int idx=1;
        for (WebElement r: cartRows){
            List<WebElement> cells = r.findElements(By.tagName("td"));
            Row row = s.createRow(idx++);
            row.createCell(0).setCellValue(cells.get(1).getText());
            row.createCell(1).setCellValue(cells.get(2).getText());
        }

        Row totalRow = s.createRow(idx);
        totalRow.createCell(0).setCellValue("Total");
        totalRow.createCell(1).setCellValue(getDisplayedTotal());

        FileOutputStream fos = new FileOutputStream(path);
        wb.write(fos);
        fos.close();
        wb.close();
    }
}
