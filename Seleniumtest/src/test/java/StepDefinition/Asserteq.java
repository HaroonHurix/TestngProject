package StepDefinition;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Baseclass.Base;
import PageExecution.Login;

public class Asserteq extends Base {

    Login loginPage;

    @BeforeClass
    public void setUp() {
        browserLaunch();
        loadUrl("https://practicetestautomation.com/practice-test-login/");
        loginPage = new Login();
        System.out.println("✅ Browser launched and URL loaded successfully.");
    }

    @Test
    public void verifyValidLogin() throws InterruptedException {
        String username = "student";
        String password = "Password123";

        loginPage.login(username, password);
        Thread.sleep(2000);

        // Locate success message
        String actualMessage = driver.findElement(By.xpath("//h1")).getText();
        String expectedMessage = "Logged In Successfully";

        // ✅ Assertion (TestNG)
        Assert.assertEquals(actualMessage, expectedMessage, "❌ Login message mismatch!");

        System.out.println("✅ Login validation passed — Expected: " + expectedMessage + " | Actual: " + actualMessage);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("🟢 Test execution completed and browser closed.");
    }
}
