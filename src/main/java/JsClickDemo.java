import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JsClickDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);

        String projectDir = System.getProperty("user.dir"); //path tới project hiện tại
        String webUrl = projectDir + "/src/main/resources/web/demo_hiddenButton/click_intercepted_exception_demo.html";

        chromeDriver.get(webUrl);

        By byBtnClickMe = By.xpath("//div[@id='demo1']/button[text()='Click Me!']");
        WebElement btnClickMe = chromeDriver.findElement(byBtnClickMe);
        System.out.println(btnClickMe.isDisplayed()); // true vì opacity > 0

//        btnClickMe.click(); // throw ElementClickInterceptedException

        //Force click bang javascript (workaround)
        JavascriptExecutor jsExecutor = (JavascriptExecutor) chromeDriver;
        jsExecutor.executeScript("arguments[0].click()", btnClickMe);

        Thread.sleep(3000);

        chromeDriver.quit();

    }
}
