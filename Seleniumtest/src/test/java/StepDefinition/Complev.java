package StepDefinition;

import org.openqa.selenium.By;
import Baseclass.Base;
import PageExecution.Login;

public class Complev extends Base {

    // 🔹 Validation logic
    public void validateLogin(String username, String password) throws InterruptedException {

        // Step 1: Clear previous input fields before every test
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("password")).clear();

        System.out.println("--------------------------------------------------");
        System.out.println("Testing with Username: '" + username + "', Password: '" + password + "'");

        // Step 2: If username or password is empty
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("⚠ Login disabled — username or password is empty.");
        } 
        // Step 3: Perform login
        else {
            Login loginPage = new Login();
            loginPage.login(username, password); // ✅ uses your login() method
            Thread.sleep(1500);

            // Step 4: Validate outcome
            if (driver.findElements(By.xpath("//h1[text()='Logged In Successfully']")).size() > 0) {
                System.out.println("✅ Login successful! Dashboard displayed.");
                driver.navigate().back();
                Thread.sleep(1000);
            } 
            else if (driver.findElements(By.id("error")).size() > 0) {
                System.out.println("❌ Invalid credentials — error message displayed.");
            } 
            else {
                System.out.println("⚠ Login failed — no expected element found.");
            }
        }
    }

    // 🔹 Main method
    public static void main(String[] args) throws InterruptedException {
        browserLaunch();
        loadUrl("https://practicetestautomation.com/practice-test-login/");

        Complev test = new Complev();

        // 8 login combinations
        test.validateLogin("", "");                         // empty username & password
        test.validateLogin("student", "");                  // empty password
        test.validateLogin("", "Password123");              // empty username
        test.validateLogin("student", "wrongpass");         // invalid password
        test.validateLogin("wronguser", "Password123");     // invalid username
        test.validateLogin("wronguser", "wrongpass");       // both invalid
        test.validateLogin("student", "Password123");       // valid credentials
        test.validateLogin("STUDENT", "password123");       // case-sensitive check

        driver.quit();
        System.out.println("\n✅ Test execution completed!");
    }
}
