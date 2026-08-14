import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Buttons {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String url = "https://anarabbas.com/labs/auto-lab";

        driver.get(url);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        Actions action = new Actions (driver);
        JavascriptExecutor js = (JavascriptExecutor) driver;


        WebElement buttonsMenu = driver.findElement(By.xpath("//button[text()=' Buttons']"));
        js.executeScript("arguments[0].scrollIntoView(true)", buttonsMenu);
        buttonsMenu.click();






        WebElement primaryClick = driver.findElement(By.id("clickBtn"));
        primaryClick.click();

        WebElement doubleBtn = driver.findElement(By.id("dblBtn"));
        doubleBtn.click();
        action.doubleClick(doubleBtn).perform();

        WebElement rightClick = driver.findElement(By.id("rcBtn"));
        action.contextClick(rightClick).perform();

        WebElement disableBtn = driver.findElement(By.xpath("//button[text()='Disabled']"));
        System.out.println("Düymənin statusu Enable-dır? " + disableBtn.isEnabled());





    }
}
