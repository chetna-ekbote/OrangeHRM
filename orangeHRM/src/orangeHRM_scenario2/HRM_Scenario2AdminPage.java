package orangeHRM_scenario2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HRM_Scenario2AdminPage {
	WebDriver d1;
	WebDriverWait wait;

	@FindBy(xpath ="//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li") List<WebElement> sideMenuOption;
	@FindBy(xpath ="//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li [1]") WebElement admin;
	@FindBy(xpath = "//h6[text()='Admin']") WebElement AdminValidation;
	@FindBy(xpath = "//*[@class=\"oxd-form-row\"]/div/div/div/div [2]/input") WebElement username;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div") WebElement userRole;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]") WebElement userStatus;
	@FindBy(css = "button[type='submit']") WebElement search;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span") WebElement ResultRow;
	@FindBy(css = "div[class=\"orangehrm-container\"]") WebElement RecordTable;


	public HRM_Scenario2AdminPage(WebDriver d1) {
		this.d1 = d1;
		this.wait = new WebDriverWait(d1,Duration.ofSeconds(10));
		PageFactory.initElements(d1,this);
	}

	public int getSideMenuOptions() {
		wait.until(ExpectedConditions.visibilityOfAllElements(sideMenuOption));
		return sideMenuOption.size();

	}

	public void ClickAdmin() {
		wait.until(ExpectedConditions.elementToBeClickable(admin));
		admin.click();
	}

	public boolean AdminPageValidation() {
		return wait.until(ExpectedConditions.visibilityOf(AdminValidation)).isDisplayed();
	}

	public void searchByUsername(String uname) {
		wait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys(uname);

		wait.until(ExpectedConditions.elementToBeClickable(search)).click();

	}

	public void searchByUserRole() {
		wait.until(ExpectedConditions.visibilityOf(userRole)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role=\"listbox\"]/div [2]/span"))).click();		 
		wait.until(ExpectedConditions.elementToBeClickable(search)).click();

	}

	public void SearchByStatus() {
		wait.until(ExpectedConditions.visibilityOf(userStatus)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role=\"listbox\"]/div [2]/span"))).click();		 

		wait.until(ExpectedConditions.elementToBeClickable(search)).click();

	}

	public boolean isResultPresent() {
		return wait.until(ExpectedConditions.visibilityOf(RecordTable)).isDisplayed();
	}

	public String GetRecord() {
		return  wait.until(ExpectedConditions.visibilityOf(ResultRow)).getText();

	}

}
