import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JsExecutorDemo {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);

        Logger logger = Logger.getLogger("");
        logger.setLevel(Level.FINE);
        Arrays.stream(logger.getHandlers()).forEach(handler -> {
                    handler.setLevel(Level.FINE);
                });

        chromeDriver.manage().window().maximize(); // maximize windows
        chromeDriver.get("https://www.letskodeit.com/practice"); // home page

        chromeDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(60)); // timeout cho JavascriptExecutor
        JavascriptExecutor jsExecutor = (JavascriptExecutor) chromeDriver;
        String title = jsExecutor.executeScript("return document.title").toString();
        System.out.println("Page Title: " + title);

        chromeDriver.quit();
    }
}
