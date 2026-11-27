/*Problem Statement: Automate a scenario where clicking a button triggers a JavaScript Confirmation Alert.
Print the alert text to the console, accept the alert,
 and then trigger a Prompt Alert, enter "Automation Test" into it, and dismiss it.*/


package Part_2.Task_2;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


//Website Source:- https://testdojo.dev/browser/alerts
public class Handling_JavaScript_Alerts_And_Popups {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testdojo.dev/browser/alerts");
        WebElement cofirmAlert=driver.findElement(By.xpath("//button[@id='alert-confirm-btn']"));
        cofirmAlert.click();
        System.out.println("Confirmation Alert is Clicked");
        Alert alert=driver.switchTo().alert();
        System.out.println("Confirmation Alert Text:- "+alert.getText());
        alert.accept();
        System.out.println("Confirmation Alert Accepted.");
        WebElement promptAlert=driver.findElement(By.xpath("//button[@id='alert-prompt-btn']"));
        promptAlert.click();
        System.out.println("Prompt Alert Clicked..");
        alert=driver.switchTo().alert();
        alert.sendKeys("Automation Test");
        alert.dismiss();
    }
}