import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class HandleNewWindow {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows
        chromeDriver.get("https://www.letskodeit.com/practice"); // home page

        //khai bao WebDriverWait
        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));

        //Truoc khi click Open Window button
        String parentWindowId = chromeDriver.getWindowHandle();
        System.out.println("Parent window: " + parentWindowId);

        By byBtnOpenWindow = By.id("openwindow");
        WebElement btnOpenWindow = wait.until(ExpectedConditions.visibilityOfElementLocated(byBtnOpenWindow));

        //Click Open Window button
        btnOpenWindow.click();

        //Sau khi click --> new window xuat hien
        //Lay tat ca id cua windows
        Set<String> allWindowIds = chromeDriver.getWindowHandles();
        System.out.println("All Window IDs: " + allWindowIds);

        //Switch sang window mới
        //Duyện set
        for(String windowId : allWindowIds) {
            if(!windowId.equals(parentWindowId)) {
                //Tìm dc window mới
                chromeDriver.switchTo().window(windowId);
                break; //thoát vòng lặp
            }
        }

        System.out.println("Title: " + chromeDriver.getTitle());

        By byLblAllCoursesHeader = By.xpath("//h1[text()='All Courses']");
        WebElement lblAllCoursesHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(byLblAllCoursesHeader));
        System.out.println("Is Displayed: " + lblAllCoursesHeader.isDisplayed());

        chromeDriver.quit();

    }
}
