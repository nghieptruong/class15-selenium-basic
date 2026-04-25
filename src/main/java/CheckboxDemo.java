import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CheckboxDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); // tat automation bar
        options.setExperimentalOption("useAutomationExtension", false);             // tat automation bar

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize(); // maximize windows
        chromeDriver.get("https://www.letskodeit.com/practice"); // home page

        Thread.sleep(3000);

//        //check on 'BMW'
//        By byChkBmx = By.id("bmwcheck");
//        WebElement chkBmx = chromeDriver.findElement(byChkBmx);
//        chkBmx.click();
//
//        //Kiem tra checkbox co duoc chon hay ko
//        boolean isChecked = chkBmx.isSelected();
//        System.out.println(isChecked);

        //bo chon bmw checkbox
        setCheckbox(chromeDriver,"bmw", false);

        Thread.sleep(3000);

        chromeDriver.quit();
    }
    public static void setCheckbox(WebDriver chromeDriver, String name, boolean status) {
        // %s is placeholder (cái str tạm de replace value)
        // xu ly dynamic locator (locator động)
        String locator = "//label[@for='%s']/input[@type='checkbox']";
        String chkLocator = String.format(locator, name); // thay thế động value
        System.out.println(chkLocator);

        By byChk = By.xpath(chkLocator);
        WebElement chkElement = chromeDriver.findElement(byChk);

        //kiem tra
        boolean isChecked = chkElement.isSelected(); // true: checkbox dang chon, false: checkbox ko dc chon
        if(isChecked != status) {
            chkElement.click();
        }
    }
}
