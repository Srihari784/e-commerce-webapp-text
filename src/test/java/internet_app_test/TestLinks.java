package internet_app_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestLinks {
  public static void main(String []args) {
    	WebDriver driver=new EdgeDriver();
    	  driver.manage().window().maximize();
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
   
          String url = "https://www.flipkart.com";
          driver.get(url);
   
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("a")));
   
          List<WebElement> links = driver.findElements(By.tagName("a"));
   
          System.out.println("===================");
          System.out.println("Page: " + url);
          System.out.println("Total <a> links found: " + links.size());
   
          for (WebElement link : links) {
              String text = link.getText().trim();
              String href = link.getAttribute("href");
   
              if (text.isEmpty()) {
                  String title = link.getAttribute("title");
                  String aria = link.getAttribute("aria-label");
   
                  if (title != null && !title.trim().isEmpty()) {
                      text = "{title} " + title.trim();
                  } else if (aria != null && !aria.trim().isEmpty()) {
                      text = "{aria-label} " + aria.trim();
                  } else {
                      text = "{no visible text}";
                  }
              }
   
              System.out.println("Link Text: " + text + " | Href: " + href);
          }
   
          driver.quit();
    	
    	
    	
    }
    }
	
	
	
	
	
	

