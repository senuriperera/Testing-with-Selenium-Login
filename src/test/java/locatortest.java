import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatortest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        //driver.get("https://demowebshop.tricentis.com/");

        //ID locator
        //driver.findElement(By.id("small-searchterms")).sendKeys("Apple");

        //class locator
        //driver.findElement(By.className("search-box-button")).click();

        //link
        //driver.findElement(By.linkText("My account")).click();

        driver.manage().window().maximize();

        driver.quit();
    }
}
