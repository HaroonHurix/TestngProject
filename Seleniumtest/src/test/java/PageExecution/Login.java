package PageExecution;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import PageFactory.Element;
import Baseclass.Base;
import PageFactory.Element;



public class Login extends Element{



	public Login() {
	    super(); 
	}

	public void login(String username, String password) {
        driver.findElement(By.id(usernameZ)).sendKeys(username);
        driver.findElement(By.id(passwordZ)).sendKeys(password);
        driver.findElement(By.id(loginbutton)).click();
    }
    
    


}

