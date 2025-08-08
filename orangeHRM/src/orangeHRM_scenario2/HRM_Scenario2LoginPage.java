package orangeHRM_scenario2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HRM_Scenario2LoginPage {
	WebDriver d1;
	WebDriverWait wait;
	
	@FindBy(css = "input[name='username']") WebElement Username;
    @FindBy(css = "input[name='password']") WebElement Password;
    @FindBy(css = "button[type='submit']") WebElement LogIn;
    
    public HRM_Scenario2LoginPage(WebDriver d1) {
    	this.d1 = d1;
    	PageFactory.initElements(d1, this);
    	this.wait = new WebDriverWait(d1,Duration.ofSeconds(10));
    	
    }
    
    public void HRM_login(String User,String Pass) {
    	wait.until(ExpectedConditions.visibilityOf(Username));
    	Username.sendKeys(User);
    	
    	wait.until(ExpectedConditions.visibilityOf(Password));
    	Password.sendKeys(Pass);
    	
    	wait.until(ExpectedConditions.elementToBeClickable(LogIn));
    	LogIn.click();
    	
    }
    

}
