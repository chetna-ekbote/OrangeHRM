package orangeHRM_scenario1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HRM_Scenario1LoginPage {
	WebDriver d1;
	WebDriverWait wait;
	
	@FindBy(name = "username") WebElement Username;
	@FindBy(name = "password") WebElement Password;
	@FindBy(xpath = "//*[@type='submit']") WebElement LogInbtn;
	@FindBy(xpath = "//*[@id='app']/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i") WebElement Dropdown;
	@FindBy(linkText  = "Logout") WebElement logOut;
	
	public HRM_Scenario1LoginPage(WebDriver d1) {
		this.d1 = d1;
		PageFactory.initElements(d1,this);
		wait = new WebDriverWait(d1,Duration.ofSeconds(10));
	}
	
	public void Login(String user,String pass) {
		wait.until(ExpectedConditions.visibilityOf(Username));
		Username.sendKeys(user);
		
		wait.until(ExpectedConditions.visibilityOf(Password));
		Password.sendKeys(pass);
		
		wait.until(ExpectedConditions.elementToBeClickable(LogInbtn));
		LogInbtn.click();
	}
	
	public void logout() {
		wait.until(ExpectedConditions.elementToBeClickable(Dropdown)).click();
		wait.until(ExpectedConditions.visibilityOf(logOut));
		logOut.click();
	}
	
	public void sleep() {
		try{
			Thread.sleep(3000);
		}catch(Exception e) {
			e.getMessage();
		}
	}

}
