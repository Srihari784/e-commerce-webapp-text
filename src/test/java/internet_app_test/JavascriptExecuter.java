package internet_app_test;


import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.edge.EdgeDriver;
 
public class JavascriptExecuter { 
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 
        driver.get("https://the-internet.herokuapp.com"); 
 
        JavascriptExecutor js = (JavascriptExecutor) driver;
 
        String title = (String) js.executeScript("return document.title;");
        String url   = (String) js.executeScript("return document.URL;");
        System.out.println("Title using JS: " + title);
        System.out.println("URL using JS: " + url);
 
        js.executeScript("window.scrollBy(0, 700);");
        Thread.sleep(1500);
 
        WebElement inputsLink = driver.findElement(By.linkText("Inputs"));
 
        js.executeScript("arguments[0].scrollIntoView(true);", inputsLink);
        Thread.sleep(1500);
 
        js.executeScript("arguments[0].style.border='4px solid red';", inputsLink);
        
        js.executeScript("arguments[0].click();", inputsLink);
        Thread.sleep(1500);
        Thread.sleep(1500);
        WebElement inputBox=driver.findElement(By.tagName("input"));
        
        js.executeScript("arguments[0].value='123456'",inputBox);
 
        
for(int i=0;i<3;i++) {
	
	js.executeScript("arguments[0].style.backgroundColor='yellow';",inputBox);
	Thread.sleep(800);
	js.executeScript("arguments[0].backgroundColour='White';", inputBox);
	Thread.sleep(800);
	js.executeScript("arguments[0].backgroundColour='green';", inputBox);
	Thread.sleep(800);
}
    }
}
 