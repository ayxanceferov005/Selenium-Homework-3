import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;

import java.time.Duration;

public class Alerts_and_Modal {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String url = "https://anarabbas.com/labs/auto-lab";
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement alertsModal =
                driver.findElement(By.xpath("//button[@data-p='modal']"));

        js.executeScript("arguments[0].scrollIntoView(false);", alertsModal);
        alertsModal.click();


        ///SIMPLE ALERT
        WebElement alertBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("alertBtn")));
        alertBtn.click();

        Alert sadeAlert = driver.switchTo().alert();
        System.out.println("Sadə Alert pəncərəsində olan məlumat: " + sadeAlert.getText());
        sadeAlert.accept();

        /// COMFIRM OR DISMISS ALERT
        WebElement confirmBtn = driver.findElement(By.id("confirmBtn"));
        confirmBtn.click();
        Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Confirm Alert pəncərəsində olan məlumat: " + confirmAlert.getText());
        confirmAlert.dismiss();


        /// PROMPT ALERT
        WebElement promptBtn = driver.findElement(By.id("promptBtn"));
        promptBtn.click();

        Alert promptAlert =  wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Promt Alert pəncərəsində olan məlumat: " + promptAlert.getText());
        promptAlert.sendKeys("Aykhan");
        promptAlert.accept();



        ///MODAL
        // Modal DOM daxilindədir, ona görə findElement istifadə olunur.

        WebElement modalBtn = driver.findElement(By.id("openModal"));
        modalBtn.click();

        WebElement modalInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modalInput")));
        modalInput.sendKeys("Salamlar");

        WebElement modalSubmit = driver.findElement(By.id("modalSubmit"));
        modalSubmit.click();

        driver.close();



    }
}
