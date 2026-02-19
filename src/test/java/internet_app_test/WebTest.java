package internet_app_test;
 
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
 
public class WebTest {
	
	@Test
	public void demoWebDriverCommands()
	{
		WebDriver driver=new ChromeDriver();
		try {
			
			driver.manage().window().maximize();
			
			driver.get("https://the-internet.herokuapp.com");
			
			String title = driver.getTitle();
			System.out.println("Page title "+title);
			
			String currentUrl=driver.getCurrentUrl();
			System.out.println("Current URL: "+currentUrl);
			
			driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");
			
			System.out.println("After navigate().to()");
			System.out.println("Title: "+driver.getTitle());
			System.out.println("URL: "+driver.getCurrentUrl());
			
		}finally {
			driver.quit();
		}
	}
}