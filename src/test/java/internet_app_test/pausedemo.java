package internet_app_test;

public class pausedemo {

	
	

	 WebDriver driver = new EdgeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

	        WebElement addBtn = driver.findElement(By.xpath("//button[text()='Add Element']"));

	        Actions actions = new Actions(driver);

}
