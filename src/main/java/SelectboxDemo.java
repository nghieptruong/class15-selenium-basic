import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class SelectboxDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows

        //khai bao implicit wait (wait ngam dinh) --> 10s
        chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        chromeDriver.get("https://www.letskodeit.com/practice"); // home page

        Thread.sleep(3000);

        ZonedDateTime startTime = null;
        try {

            startTime = ZonedDateTime.now();
            System.out.println("Start Time: " + startTime);

            By byCarSelect = By.id("carselect");
            WebElement elementCarSelect = chromeDriver.findElement(byCarSelect);
            Select selCarDropDown = new Select(elementCarSelect);

            //chon theo text
//        selCarDropDown.selectByVisibleText("BMW");

            //chon theo value
//        selCarDropDown.selectByValue("benz");

            //chon theo index
            selCarDropDown.selectByIndex(2);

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
