package OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmployeeListPage {

	private WebDriver driver;

    public EmployeeListPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public boolean verifyEmployee(String fullName) {
    	By employee = By.xpath("//div[@class='oxd-table-cell']//div[text()='" + fullName + "']");
    	return driver.findElements(employee).size()>0;
    }
}
