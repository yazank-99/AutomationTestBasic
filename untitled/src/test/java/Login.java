import AssistantMethods.ManageDriver;
import org.apache.commons.logging.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login extends ManageDriver {
    @Test
    public void ValidLogin() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        AddToCart();
    }

    public void AddToCart() {

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
        driver.findElement(By.id("shopping_cart_container")).click();
        driver.findElement(By.id("checkout")).click();
        Payment();
    }


    public void Payment() {
        driver.findElement(By.id("first-name")).sendKeys("Yazan");
        driver.findElement(By.id("last-name")).sendKeys("Khaled1");
        driver.findElement(By.id("postal-code")).sendKeys("456");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.id("continue")).click();
        String amountText = driver.findElement(By.className("summary_total_label")).getText();
        String cleanAmount = amountText.replaceAll("[^0-9.]", "");
        double check = Double.parseDouble(cleanAmount);
        if (check > 0.00){
            driver.findElement(By.id("finish")).click();
        }
        else {
            System.out.println("Amount is 0 or less: " + check);
        }
        Logout();
    }
    public  void Logout(){
        driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();
    }


}
