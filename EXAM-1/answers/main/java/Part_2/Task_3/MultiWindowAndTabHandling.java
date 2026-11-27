
/*Problem Statement: Open a webpage containing a link that opens in a new browser tab.
Click the link, switch to the newly opened tab,
 extract and print its page title, close the new tab,
 and switch control back to the parent window.*/

package Part_2.Task_3;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.Set;

//WebSite Soruce:- https://www.hyrtutorials.com/p/window-handles-practice.html#google_vignette
public class MultiWindowAndTabHandling {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html#google_vignette");
        System.out.println("First WebPage (Parent) Title:- "+driver.getTitle());
        String parentHandle=driver.getWindowHandle();
        WebElement newPage=driver.findElement(By.xpath("//button[@id='newTabBtn']"));
        newPage.click();
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentHandle))
            {
                System.out.println("Driver Switched To Child or New Page");
                driver.switchTo().window(handle);
            }
        }
        System.out.println("New Page Title:- "+driver.getTitle());
        driver.close();
        driver.switchTo().window(parentHandle);
        System.out.println("Sriver Switched Back To Parent Handle");
    }
}
