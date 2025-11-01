package PageExecution;
import org.openqa.selenium.By;


public class Overriding extends Login {

    @Override
    public void login(String username, String password) {
        System.out.println("Admin login — overriding parent login method");
        driver.findElement(By.id("adminUser")).sendKeys(username);
        driver.findElement(By.id("adminPass")).sendKeys(password);
        driver.findElement(By.id("adminSubmit")).click();
        
        
    }
}
