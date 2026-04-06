import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class chrometest
{
    public static void main(String[] args) {
      WebDriver driver = new ChromeDriver();

      //navigate to website
      driver.get("https://roboticqa.com");

      //maximize window
      driver.manage().window().maximize();

      //close current window
      driver.quit();
    }
}
