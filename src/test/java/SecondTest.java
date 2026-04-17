import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://nfhslearn.com/");
		System.out.println("Page Title: " + driver.getTitle());

        driver.quit();

	}

}
