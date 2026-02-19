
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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PauseActions {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
//
//    @AfterMethod(alwaysRun = true)
//    public void teardown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }

    @Test
    public void demoPauseWithDuration() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        Actions actions = new Actions(driver);

        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Add Element']"))
        );

      
        actions
            .moveToElement(addBtn).click().pause(Duration.ofMillis(6000)) .click().pause(Duration.ofMillis(4000)).perform(); 

      
        wait.until(d -> d.findElements(By.cssSelector("button.added-manually")).size() >= 2);

        List<WebElement> deleteButtons = driver.findElements(By.cssSelector("button.added-manually"));
        Assert.assertTrue(deleteButtons.size() >= 2,
                "Expected at least 2 delete buttons after two clicks with pauses.");
    }
}
