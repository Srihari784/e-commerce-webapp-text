package internet_app_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver=new EdgeDriver();
    	 driver.manage().window().maximize();
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 driver.get("htpps://practice.expandtesting.com/dropdown");
    	 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	 WebElement simpleDropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
    	 Select select=new Select(simpleDropdown);
    	 List<WebElement>options=select.getOptions();
    	 System.out.println("Total items in simple dropdown: "+options.size());
    	 for(int i=0;i<options.size();i++) {
    		 System.out.println((i+1)+"");
    	 }
	}

}
