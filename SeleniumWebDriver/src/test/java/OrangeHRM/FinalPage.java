package OrangeHRM;

import java.time.Duration;

public class FinalPage extends Basesetup {

	public static void main(String[] args) {
		FinalPage test = new FinalPage();
		test.run();

	}
	
	public void run() {
		setUp();
		
		Loginpage loginpage=new Loginpage(driver);
		DashBoardPage dashboardPage = new DashBoardPage(driver);
        PIMpage pimPage = new PIMpage(driver);
        EmployeeListPage employeeListPage = new EmployeeListPage(driver);
        
        loginpage.login("Admin", "admin123");
        
        dashboardPage.navigateToPIM();
        
        String[][] employees= {
        		{"Disha","Ram"},
        		{"Meena","K"},
        		{"Shreya","Patil"}
        };
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        
        for(String[] emp:employees) {
        	pimPage.addEmployee(emp[0], emp[1]);
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        	dashboardPage.navigateToPIM();
        }
        
        pimPage.EmployeeList();
        for(String[] emp:employees) {
        	String fullName=emp[0]+" "+emp[1];
        	if(employeeListPage.verifyEmployee(fullName)) {
        		System.out.println("Name Verified " +fullName);
        	}else {
        		System.out.println("Employee not found " +fullName);
        	}
        }
        
        dashboardPage.logout();
        
        Quit();
        
	}
	

}
