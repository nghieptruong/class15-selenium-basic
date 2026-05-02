import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandleAlert {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows
        chromeDriver.get("https://www.letskodeit.com/practice"); // home page

        //khai bao WebDriverWait
        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));

        By byBtnAlert = By.id("alertbtn");
        WebElement btnAlert = wait.until(ExpectedConditions.visibilityOfElementLocated(byBtnAlert));
        btnAlert.click();

        Thread.sleep(3000);

        Alert alert = chromeDriver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();

        chromeDriver.quit();
    }
}
