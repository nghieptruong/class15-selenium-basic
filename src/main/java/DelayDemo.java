import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class DelayDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows

        //Khai bao 1 WebDriverWait (Explitcit wait - wait tường minh)
        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));


        chromeDriver.get("C:\\Data\\Training\\Automation_Testing\\class15\\class15-selenium-basic\\src\\main\\resources\\web\\demo_delay\\index.html"); // home page

        ZonedDateTime startTime = null;
        try {

            startTime = ZonedDateTime.now();
            System.out.println("Start Time: " + startTime);

            By byTxtUsername = By.id("username");
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(byTxtUsername));
            element.sendKeys("hello");

        } catch (Exception e) {
            throw e;
        } finally {
            ZonedDateTime endTime = ZonedDateTime.now();
            System.out.println("End Time: " + endTime);

            long duration = ChronoUnit.SECONDS.between(startTime, endTime);
            System.out.println("Duration: " + duration);

            chromeDriver.quit();

        }
    }
}
