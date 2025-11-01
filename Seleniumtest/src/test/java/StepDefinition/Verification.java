package StepDefinition;

import org.openqa.selenium.By;
import Baseclass.Base;
import PageExecution.Login;

public class Verification extends Base {

    public static void main(String[] args) throws Exception {

        // Step 1: Launch browser and open URL
        browserLaunch();
        loadUrl("https://practicetestautomation.com/practice-test-login/");

        // Step 2: Create object for Login class
        Login loginPage = new Login();

        // Step 3: Define test data (username, password)
        String[][] testData = {
            {"invalidUser", "Password123"},   // invalid username + valid password
            
            {"student", "invalidPass"},       // valid username + invalid password
            
            {"invalidUser", "invalidPass"},   // invalid username + invalid password
            
            {"student", "Password123"}        // valid username + valid password
        };

        // Step 4: Loop through all test data
        for (int i = 0; i < testData.length; i++) {

            String username = testData[i][0];
            String password = testData[i][1];

            System.out.println("\n🔹 Test " + (i + 1) + ": Trying username = " + username + " , password = " + password);

            // Step 5: Perform login
            loginPage.login(username, password);
            Thread.sleep(2000);

            // Step 6: Check if login successful
            if (driver.findElements(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).size() > 0) {
                System.out.println(" Login successful for: " + username);
                break; // stop testing once success
            } else {
                System.out.println(" Login failed for: " + username);
                driver.navigate().refresh(); // reset page for next attempt
                Thread.sleep(1000);
            }
        }

        // Step 7: Close browser
       // driver.quit();
        System.out.println("\n Test execution completed successfully.");
    }
}
