import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TableDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows
        chromeDriver.get("https://www.letskodeit.com/practice"); // home page

        Thread.sleep(3000);

//        By byCell1 = By.xpath("//table/tbody/tr[1]/th");
//        WebElement cell1 = chromeDriver.findElement(byCell1);
//        String cellValue = cell1.getText();
//        System.out.println(cellValue);

        //lay gia tri hàng 2 cột 3
        String value = getTableCell(chromeDriver, 2, 3);
        System.out.println(value);

        Thread.sleep(3000);

        chromeDriver.quit();
    }
    public static String getTableCell(WebDriver driver, int row, int col) {
        String templateLocator = "//table/tbody/tr[%s]/*[%s]";
        String cellLocator = String.format(templateLocator, row, col);
        By byCell = By.xpath(cellLocator);
        WebElement cellElement = driver.findElement(byCell);
        String value = cellElement.getText();
        return value;
    }
}
