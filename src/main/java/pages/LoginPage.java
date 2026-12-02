package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver d;
	By username = By.name("username");
    By password = By.name("password");
    By login = By.xpath("//button[@type='submit']");
    By message = By.xpath("//h6[text()='Dashboard']");
    
    public void enterUsername(String u) {
    	d.findElement(username).sendKeys(u);
    }
    
    public void enterPassword(String p) {
    	d.findElement(password).sendKeys(p);
    }
    
    public void clickOnLogin() {
        d.findElement(login).click();
    }
    
    public String getMessage() {
        return d.findElement(message).getText();
    }
    
    public LoginPage(WebDriver d) {
        this.d = d;
    }


}
