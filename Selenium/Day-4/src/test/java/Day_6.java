import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.io.IOException;

public class Day_6 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
//        driver.get("https://the-internet.herokuapp.com/hovers");
//        Actions actions=new Actions(driver);
//        WebElement element = driver.findElement(By.xpath("//div[@class='example']//div[1]//img[1]"));
//        actions.moveToElement(element).perform();
//        Thread.sleep(2000);
//        actions.click(element).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build();
        driver.get("https://the-internet.herokuapp.com/");
        JavascriptExecutor js=(JavascriptExecutor) driver;
        WebElement element=driver.findElement(By.xpath("//a[normalize-space()='A/B Testing']"));
        js.executeScript("arguments[0].click()",element);
        driver.navigate().back();
        js.executeScript("window.scrollBy(0,500)");
        element=driver.findElement(By.xpath("//a[normalize-space()='WebSocket']"));
        js.executeScript("arguments[0].scrollIntoView(true)",element);
        js.executeScript("arguments[0].click()",element);
        element=driver.findElement(By.xpath("//button[@id='connect']"));
        js.executeScript("arguments[0].click()",element);
//        js.executeScript("arguments[0].value='Bhanu'",element);
        js.executeScript("return document.title;");
    }
}
