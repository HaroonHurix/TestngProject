package StepDefinition;

import Baseclass.Base;
import PageExecution.Login;
import com.aventstack.extentreports.Status;

public class Steps extends Base {

    public static void main(String[] args) {

        startReport("LoginReport", "Automation Report", "Chrome", "QA", "Haroon Basha");
        test = extent.createTest("Verification Test");

        browserLaunch();
        test.log(Status.INFO, "Browser launched successfully");

        loadUrl("https://practicetestautomation.com/practice-test-login/");
        test.log(Status.INFO, "Navigated to login page");

        Login loginPage = new Login();
        loginPage.login("student", "Password123");
        test.log(Status.PASS, "Verification executed successfully");

        System.out.println("✅ Verification test executed successfully!");
        driver.quit();
        test.log(Status.INFO, "Browser closed");

        endReport();
        System.out.println("📄 Extent report generated successfully!");
    }
}
