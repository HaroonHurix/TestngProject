package StepDefinition;



import org.openqa.selenium.By;
import org.testng.annotations.*;
import Baseclass.Base;
import PageExecution.Login;

public class Methods extends Base {

    Login loginPage;

    // 🔹 Runs BEFORE every @Test method
    @BeforeMethod
    public void setUp() {
        browserLaunch();   // Launches browser before every test
        loadUrl("https://practicetestautomation.com/practice-test-login/");
        loginPage = new Login();
        System.out.println("✅ Browser launched and URL loaded successfully (BeforeMethod).");
    }

    // 🔹 Each @Test will run separately with a fresh browser
    @Test(priority = 1)
    public void testInvalidUsername() throws InterruptedException {
        loginPage.login("invalidUser", "Password123");
        Thread.sleep(2000);
        System.out.println("❌ Invalid username test completed.");
    }

    @Test(priority = 2)
    public void testInvalidPassword() throws InterruptedException {
        loginPage.login("student", "invalidPass");
        Thread.sleep(2000);
        System.out.println("❌ Invalid password test completed.");
    }

    @Test(priority = 3)
    public void testBothInvalid() throws InterruptedException {
        loginPage.login("invalidUser", "invalidPass");
        Thread.sleep(2000);
        System.out.println("❌ Both invalid test completed.");
    }

    @Test(priority = 4)
    public void testValidLogin() throws InterruptedException {
        loginPage.login("student", "Password123");
        Thread.sleep(2000);
        if (driver.findElements(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).size() > 0) {
            System.out.println("✅ Valid login successful.");
        } else {
            System.out.println("❌ Valid login failed.");
        }
    }

    // 🔹 Runs AFTER every @Test method
    @AfterMethod
    public void tearDown() {
        driver.quit();
        System.out.println("🟢 Browser closed (AfterMethod).");
    }
}
