package internet_app_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class keyboardmouse {
	

    private WebDriver driver;
    private WebDriverWait wait;
    @BeforeMethod
   public void setup() {
	   driver = new EdgeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	   wait=new WebDriverWait(driver,Duration.ofSeconds(12));
   }
    @Test
     
    
    public void demoKeyboardAndMouseUsingActions() {
		Actions actions=new Actions(driver);
		driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
		WebElement addBtn=wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[text()='Add Element']")));
		actions.doubleClick(addBtn).perform();
		List<WebElement> deleteButtons=driver.findElements(By.cssSelector("button.added-manually"));
		Assert.assertTrue(deleteButtons.size()>=2,
		"Double-click failed:Expected at least 2 delete buttons after doubleClick().");
		
		
	}

 

}
