package OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

	private WebDriver driver;
	
	private By userNameField = By.name("username");
	private By passwordField = By.name("password");
	private By loginBtn = By.cssSelector("button[type='submit']");
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
	}

	public void login(String username, String password) {
		driver.findElement(userNameField).sendKeys(username);
		driver.findElement(passwordField).sendKeys(password);
		driver.findElement(loginBtn).click();
	}
}
