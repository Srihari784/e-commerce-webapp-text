package internet_app_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertverifytest {
	
    private WebDriver driver;
    @BeforeMethod
   public void setup() {
	   driver = new EdgeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
   }
   @Test
   public void assertionandverification() {
	   driver.get("https://the-internet.herokuapp.com/login");
	   String pageHeading=driver.findElement(By.tagName("h2")).getText();
	   Assert.assertEquals(pageHeading,"Login Page","The page is not working");
	   WebElement user = driver.findElement(By.name("username"));
		user.sendKeys("tomsmith");
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys("SuperSecretPassword!");
		pass.submit();
	 	
		SoftAssert soft = new SoftAssert();
		
		soft.assertTrue(driver.getCurrentUrl().contains("/secure"),"Verify Failed URL does not contain secure");
		
		String flashmssg = driver.findElement(By.id("flash")).getText();
		soft.assertTrue(flashmssg.contains("You logged into a secure area!"),"Assert failed");	
		
		WebElement logout = driver.findElement(By.cssSelector("a.button.secondary.radius"));
		soft.assertTrue(logout.isDisplayed(),"Logout Button is not displayed");
		
		soft.assertAll();
	   
   }
	public void defWrongUsername(){
		driver.get("https://the-internet.herokuapp.com/login");
		WebElement user = driver.findElement(By.name("username"));
		user.sendKeys("tosdmsmith");
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys("SuperSecretPassword!");
		pass.submit();
		SoftAssert soft = new SoftAssert();
		soft.assertFalse(driver.getCurrentUrl().contains("/secure"));
		soft.assertAll();
		
	}
}
