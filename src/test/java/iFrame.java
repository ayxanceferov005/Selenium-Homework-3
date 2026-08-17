import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class iFrame {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String url = "https://anarabbas.com/labs/auto-lab";
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement iFrame =
                driver.findElement(By.xpath("//button[@data-p='iframe']"));

        js.executeScript("arguments[0].scrollIntoView(false);", iFrame);
        iFrame.click();



        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("demoFrame")));


        WebElement frameInput = driver.findElement(By.id("frameInput"));
        frameInput.sendKeys("Test Edildi");

        WebElement frameBtn = driver.findElement(By.id("frameBtn"));
        frameBtn.click();

       driver.switchTo().frame(driver.findElement(By.id("innerFrame")));

       driver.findElement(By.id("innerFrameBtn")).click();

        driver.switchTo().defaultContent();
        WebElement esasSehifedeOlanTekst = driver.findElement(
                By.xpath("//p[contains(.,'NoSuchElementException')]")
        );

        System.out.println("Əsas səhifədə olan tekest: " + esasSehifedeOlanTekst.getText());



    }
}