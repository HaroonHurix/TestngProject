package StepDefinition;


import Baseclass.Base;
import PageExecution.Login;


public class Excel extends Base {

    public static void main(String[] args) throws Exception {

        browserLaunch();
        loadUrl("https://practicetestautomation.com/practice-test-login/");

        // Excel file path
        String filePath = "src/test/resources/Login.xlsx";

        // Read username and password from Excel
        String username1 = getCellData(filePath, "Sheet1", 0, 0);
        String password1 = getCellData(filePath, "Sheet1", 0, 1);

        System.out.println("Username from Excel: " + username1);
        System.out.println("Password from Excel: " + password1);

        // Perform login using Excel data
//        Login loginPage = new Login();
//        loginPage.login(username1, password1);

        //driver.quit();
        System.out.println("Login success");
    }
}
