import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Dynamic_elements {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String url = "https://anarabbas.com/labs/auto-lab";
        driver.get(url);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement dynamicMenu =
                driver.findElement(By.xpath("//button[@data-p='dyn']"));

        js.executeScript("arguments[0].scrollIntoView(false);", dynamicMenu);
        dynamicMenu.click();


        WebElement delayButton =
                driver.findElement(By.id("delayBtn"));

        long startTime = System.currentTimeMillis();

        delayButton.click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("dynReveal")
                )
        );

        long endTime = System.currentTimeMillis();

        System.out.println("Mətn: " + message.getText());
        System.out.println("Müddət: " + (endTime - startTime) + " ms");

        driver.quit();
    }
}