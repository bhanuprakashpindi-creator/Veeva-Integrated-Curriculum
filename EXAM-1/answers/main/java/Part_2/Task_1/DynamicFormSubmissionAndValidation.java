package Part_2.Task_1;

/*Problem Statement: Write a Selenium script to navigate to a registration page,
fill in text fields (Name, Email, Password),
select a country from a standard <select> dropdown by visible text,
check a "Terms & Conditions" checkbox only if it is not already selected, and click Submit.*/

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


//Website Source:- https://www.vikasqa.com/p/blog-page.html
public class DynamicFormSubmissionAndValidation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.vikasqa.com/p/blog-page.html");
        WebElement name = driver.findElement(By.xpath("//input[@id='username']"));
        WebElement email=driver.findElement(By.cssSelector("#email"));
        WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
        name.sendKeys("Bhanu Prakash");
        System.out.println("Name Entered");
        email.sendKeys("bhanuprakash@gmail.com");
        System.out.println("Email Entered");
        password.sendKeys("BhanuPassword");
        System.out.println("Password Entered");
        WebElement genderMale=driver.findElement(By.xpath("(//input[@value='Male'])[1]"));
        genderMale.click();
        System.out.println("Selected Gender");
        WebElement country=driver.findElement(By.xpath("//select[@id='country']"));
        Select select=new Select(country);
        select.selectByVisibleText("India");
        System.out.println("Country India Selected");
        WebElement tc=driver.findElement(By.id("terms"));
        boolean selected = tc.isSelected();
        if (!selected)
        {
            tc.click();
            System.out.println("Terms And Conditions Selected..");
        }
        Thread.sleep(3000);
        WebElement submit=driver.findElement(By.cssSelector("button[type='button']"));
        if (submit.isEnabled())
        {
            submit.click();
            System.out.println("Form Submitted");
        }
        Alert alert=driver.switchTo().alert();
        System.out.println("Submission Message: "+alert.getText());
        alert.accept();
        driver.close();
    }
}
