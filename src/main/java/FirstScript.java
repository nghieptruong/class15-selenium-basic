import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class FirstScript {
    public static void main(String[] args) throws InterruptedException {
        // Open chrome browser -> navigate https://demo1.cybersoft.edu.vn/
        // Khoi tao instance chromeDriver (chromedriver)

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        //Chay voi chrome version 140
//        options.setBrowserVersion("140");

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows
        chromeDriver.get("https://demo1.cybersoft.edu.vn/");

        Thread.sleep(3000);

        chromeDriver.quit(); // Close browser & Quit chromedriver process

        //Start firefox browser (geckodriver)
//        WebDriver firefoxDriver = new FirefoxDriver();
//        firefoxDriver.get("https://demo1.cybersoft.edu.vn/");

//        //Start Edge browser (msedgedriver)
//        WebDriver edgeDriver = new EdgeDriver();
//        edgeDriver.get("https://demo1.cybersoft.edu.vn/");

//        //Start Safari browser
//        WebDriver safariDriver = new SafariDriver();
//        safariDriver.get("https://demo1.cybersoft.edu.vn/");



    }
}
