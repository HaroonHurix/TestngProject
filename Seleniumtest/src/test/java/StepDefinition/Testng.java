package StepDefinition;

import org.openqa.selenium.By;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Baseclass.Base;
import PageExecution.Login;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;


public class Testng extends Base {

    Login loginPage;

    // 🔹 Run once before all tests
    @BeforeClass
    public void setUp() {
        browserLaunch();   // from Base class
        loadUrl("https://practicetestautomation.com/practice-test-login/");
        loginPage = new Login();  // Page object
        System.out.println("✅ Browser launched and URL loaded successfully.");
    }

    // 🔹 Test all login combinations
    @Test
    public void verifyLoginScenarios() throws InterruptedException {

        String[][] testData = {
            {"invalidUser", "Password123"},   // invalid username + valid password
            {"student", "invalidPass"},       // valid username + invalid password
            {"invalidUser", "invalidPass"},   // invalid username + invalid password
            {"student", "Password123"}        // valid username + valid password
        };

        for (int i = 0; i < testData.length; i++) {

            String username = testData[i][0];
            String password = testData[i][1];

            System.out.println("\n🔹 Test " + (i + 1) + ": Trying username = " + username + " , password = " + password);

            loginPage.login(username, password);
            Thread.sleep(2000);

            if (driver.findElements(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).size() > 0) {
                System.out.println("✅ Login successful for: " + username);
                break; // stop after success
            } else {
                System.out.println("❌ Login failed for: " + username);
                driver.navigate().refresh();
                Thread.sleep(1000);
            }
        }
    }

    // 🔹 Run once after all tests
    @AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("\n🟢 Test execution completed and browser closed.");
    }
}
