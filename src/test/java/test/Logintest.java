package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;

public class Logintest {
	
	@Test
	public void verifyLogin() {
		WebDriver d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		LoginPage p=new LoginPage(d);
		
		p.enterUsername("Admin");
		p.enterPassword("admin123");
		p.clickOnLogin();
		WebDriverWait wait=new WebDriverWait(d,Duration.ofSeconds(50));
		wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h6[text()='Dashboard']")));
		Assert.assertEquals(p.getMessage(),"Dashboard");
		System.out.println("Login is Successful");
		d.quit();
	        
	       
		
	}

}
