package AssistantMethods;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class ManageDriver {
    public static WebDriver driver = new FirefoxDriver();

    @BeforeTest
    public static void open(){
        WebDriverManager.chromedriver().setup();
        driver.manage().window().maximize();
    }

    @AfterTest
    public  void quite(){
        driver.quit();
    }
    public static void NavigateToUrl(String url){
        driver.get(url);
    }
}
