package internet_app_test;



import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
 
public class checkboxes {
	@Test
	public void getCheckboxesTest() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		String url="https://the-internet.herokuapp.com/checkboxes";
		driver.get(url);
    
		List<WebElement> checkboxes=driver.findElements(By.cssSelector("#checkboxes input[type='checkbox']"));
		System.out.println("total check box "+checkboxes.size());
		WebElement checkbox1 = checkboxes.get(0);
		WebElement checkbox2 = checkboxes.get(1);
  
		System.out.println("Checkbox 1 is selected" + checkbox1.isSelected());
		System.out.println("Checkbox 2 is selected" + checkbox2.isSelected());
		
	}}
 
 