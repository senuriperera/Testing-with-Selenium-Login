import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class emptyfieldtest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("login")).click();

        Thread.sleep(3000);

        boolean error = driver.findElement(By.id("userName")).isDisplayed();
        System.out.println(error ? "Empty Fields Test Passed" : "Empty Fields Test Failed");


    }
}
