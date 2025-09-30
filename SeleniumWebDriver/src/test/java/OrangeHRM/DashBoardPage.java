package OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DashBoardPage {
	
	private WebDriver driver;
	
	private By PimModule = By.xpath("//span[text()='PIM']");
	private By dropdownBtn = By.className("oxd-userdropdown-tab");
	private By logoutBtn = By.xpath("//a[text()='Logout']");
	
	public DashBoardPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void navigateToPIM() {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(PimModule)).click().perform();
	}
	
	public void logout() {
		driver.findElement(dropdownBtn).click();
		driver.findElement(logoutBtn).click();
	}
}
