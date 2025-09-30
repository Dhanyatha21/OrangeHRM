package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMpage {

	private WebDriver driver;
	
	private By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
	private By firstNameField = By.name("firstName");
	private By lastNameField = By.name("lastName");
	private By saveBtn = By.xpath("//button[@type='submit']");
	private By employeeListTab = By.xpath("//a[text()='Employee List']");
	
	public PIMpage(WebDriver driver) {
        this.driver = driver;
    }
	
	public void addEmployee(String firstName, String lastName) {
        driver.findElement(addEmployeeBtn).click();
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(saveBtn).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }
	
	public void EmployeeList() {
        driver.findElement(employeeListTab).click();
    }
}
