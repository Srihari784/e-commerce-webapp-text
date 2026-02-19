package internet_app_test;
 
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
 
public class SearchTextBox {
	@Test
	public void verifyTest() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Thread.sleep(4000);
		WebElement prodSearchText = driver.findElement(By.name("q"));
		String defaultTextSearchBox = prodSearchText.getAttribute("placeholder");
		System.out.println("The Default Text in Search Box is "+prodSearchText);
		//clear
		prodSearchText.clear();
		prodSearchText.sendKeys("Mobile");
		prodSearchText.submit();
	 	String res=driver.findElement(By.className("RG5Slk")).getText();
	 	System.out.println("The result is"+res);	 	
	 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	 	List<WebElement> totallinks=driver.findElements(By.tagName("a"));
	 	System.out.println("No.of.links----->"+totallinks.size());
	 	
	 	
	}
}