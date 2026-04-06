import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class invalidlogin {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("userName")).sendKeys("User");
        driver.findElement(By.id("password")).sendKeys("user123");

        driver.findElement(By.id("login")).click();

        driver.manage().window().maximize();


    }
}
