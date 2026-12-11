import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumTest {
    public static void main(String[] args){
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://parabank.parasoft.com/");

        String pageTitle = driver.getTitle();
        String pageUrl = driver.getCurrentUrl();
        System.out.println("Page title: "+pageTitle);
        System.out.println("Page URL: "+pageUrl);

        driver.quit();
    }
}
