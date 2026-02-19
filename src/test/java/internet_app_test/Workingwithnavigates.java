package internet_app_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Workingwithnavigates {
        public static void main(String []args) throws InterruptedException {
        	WebDriver driver=new EdgeDriver();
        	driver.manage().window().maximize();
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
//        	driver.navigate().to("https://www.google.com/");
//        	Thread.sleep(5000);
//        	driver.navigate().forward();
//        	driver.navigate().back();
        	driver.navigate().to("https://www.chabadpotomac.com/templates/articlecco_cdo/aid/1083290/jewish/Membership-5786.htm");
        	Thread.sleep(6000);
        	List<WebElement> radios=driver.findElements(By.name("x_amount"));
        	System.out.println(radios.get(0).getAttribute("checked"));
        	System.out.println(radios.get(1).getAttribute("checked"));
                  radios.get(1).click();
             System.out.println("After click on second button");
             System.out.println(radios.get(0).getAttribute("checked"));
             System.out.println(radios.get(1).getAttribute("checked"));

        
        			
             
        }
}
