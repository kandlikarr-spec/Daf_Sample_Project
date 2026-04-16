package Github;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class loginDAFportal {

	public WebDriver driver;
	public WebDriverWait wait;

	@Test(priority = 1)

	public void logintoPortal() throws InterruptedException, IOException {

		System.setProperty("webdriver.gecko.driver",

				System.getProperty("user.dir") + "/src/test/resources/geckodriver 1 2 1.exe");

		// WebDriver driver = new FirefoxDriver();

		FirefoxOptions options = new FirefoxOptions();

		options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

		driver = new FirefoxDriver(options);

		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		
		String oName = "//span[@class='mdc-list-item__primary-text'][normalize-space()='DAF Connect']";
	
		String url = "https://portal.tst2.ct2.atos.net/#/start";
		
		//String url = "https://acc-connect.daf.com/#/start";
		
		driver.get(url);
		
		// Step 2: User click on the "Accept To Login"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Accept To Login')]"))).click();
		
		Thread.sleep(1000);
		
		//Click Next
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='mdc-button__label']"))).click();
		
		Thread.sleep(5000);
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Login for PACCAR employees']"))).click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Login for DAF dealers']"))).click();
		
		Thread.sleep(5000);			
		 
		// Step 4: User enters text in the text field "user name" from given sheet "Test Data"
		String userName = "driverrohan1@outlook.com";
		//String userName = "rohan.kandlikar@atos.net";
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Email']")))
		.sendKeys(userName);
		 
				// Step 5: User click on the "password text field"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Password']"))).click();
		 
				// Step 6: User enters text in the text field "password" from given sheet "Test Data"
		//String password = "Atos@12334";
		String password = "Atos12345@";
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Password']")))
		.sendKeys(password);
		 
				// Step 7: User click on the "login"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Login')]"))).click();
		 
				// Step 9: User click on the "organization"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@formcontrolname='organization']"))).click();
		 
				//User click on the "jabderik"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(oName))).click();
		 
				//User click on the "Role"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@formcontrolname='role']"))).click();
				
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='mdc-list-item__primary-text'][normalize-space()='CERT_Global Admin']"))).click();
		 
				//User click on the "cert global admin"
				
				// Step 8: User click on the "confirm"
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button/span[contains(text(), 'Confirm')]"))).click();
				
		//System.out.println("User"+userName+" logged in successfully");	 
				// Step 10: User click on the "Admin"
		Thread.sleep(5000);	
		
		//handleWindow objhandleWindow = new handleWindow();
		
		//objhandleWindow.handlePopup(driver, wait);

		Thread.sleep(5000);
					
						 
	}			
}


