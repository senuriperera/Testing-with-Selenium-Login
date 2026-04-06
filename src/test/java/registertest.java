import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class registertest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("newUser")).click();

        boolean registerPageLoad = driver.getCurrentUrl().contains("register");

        System.out.println(registerPageLoad ? "Navigation Successful" : "Navigation Unsuccessful");
    }
}
