// 📁 package: StepDefinition
package StepDefinition;

import org.openqa.selenium.By;
import org.testng.annotations.*;
import Baseclass.Base;
import PageExecution.Login;

public class Classsteps extends Base {

    Login loginPage;

    // 🟢 Step 1: Run once before all tests
    @BeforeClass
    public void setUp() {
        browserLaunch();
        loadUrl("https://practicetestautomation.com/practice-test-login/");
        loginPage = new Login();
        System.out.println("✅ BeforeClass → Browser launched and URL loaded");
    }

    // 🧪 Step 2: Test cases
    @Test(priority = 1)
    public void testInvalidLogin() throws InterruptedException {
        loginPage.login("invalidUser", "wrongPass");
        Thread.sleep(1000);
        System.out.println("❌ Invalid login test executed.");
    }

    @Test(priority = 2)
    public void testValidLogin() throws InterruptedException {
        loginPage.login("student", "Password123");
        Thread.sleep(1000);
        if (driver.findElements(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).size() > 0)
            System.out.println("✅ Valid login successful.");
        else
            System.out.println("❌ Valid login failed.");
    }

    // 🔴 Step 3: Run once after all tests
    @AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("🏁 AfterClass → Browser closed.");
    }
}
