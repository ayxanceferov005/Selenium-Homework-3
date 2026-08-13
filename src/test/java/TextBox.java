import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TextBox {
    public static void main(String[] args){



        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String url = "https://anarabbas.com/labs/auto-lab";

        driver.get(url);
        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(3));

        WebElement name = driver.findElement(By.id("fullName"));
        name.clear();
        name.sendKeys("Aykhan");


        WebElement mail = driver.findElement(By.id("userEmail"));
        mail.clear();
        mail.sendKeys("Aykhan@gmail.com");

        WebElement password = driver.findElement(By.id("passField"));
        password.clear();
        password.sendKeys("12345678");



    }
}
