package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	WebDriver driver;
	

@Given("Open the browser")
public void open_the_browser() {
	
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    
    }

@Given("Pass the URL")
public void pass_the_url() {
	driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    
}

@When("Enter the username in the username field")
public void enter_the_username_in_the_username_field() {
 driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin") ;   
}
@When("Enter the password in the password field")
public void enter_the_password_in_the_password_field() {
	 driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123") ;
    
}


@When("Click on login button")
public void click_on_login_button() {
	
	driver.findElement(By.xpath("//*[@type='submit']")).click() ;
	
}

@Then("validate that login is successful")
public void validate_that_login_is_successful() {
	
	try {
		Thread.sleep(5000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	Boolean status = driver.findElement(By.xpath("(//*[text()='Dashboard'])[2]")).isDisplayed() ;
	System.out.println("Login successful="+status); 

	driver.quit();
}

@When("Enter the invalid username in the username field")
public void enter_the_invalid_username_in_the_username_field() {
	driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin11") ; 
}

@When("Enter the invalid password in the password field")
public void enter_the_invalid_password_in_the_username_field() {
	driver.findElement(By.xpath("//*[@name='password']")).sendKeys("Admin1233") ; 
}

@Then("validate that login is failed")
public void validate_that_login_is_failed() {

	
	try {
		Thread.sleep(5000);
	} catch (InterruptedException e) {
		
	}
	try {
		Boolean status = driver.findElement(By.xpath("(//*[text()='Dashboard'])[1]")).isDisplayed() ;
		System.out.println("Login successful="+status); 

	} catch (Exception e) {
	
	} 

	driver.quit();
}

@When("Enter the valid password in the password field")
public void enter_the_valid_password_in_the_username_field() {
	driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123") ; 
   
}

@When("Enter the valid username in the username field")
public void enter_the_valid_username_in_the_username_field() {
	driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin") ; 
    
}

@When("Enter the null username in the username field")
public void enter_the_null_username_in_the_username_field() {
	driver.findElement(By.xpath("//*[@name='username']")).sendKeys("") ; 
    
}

@When("Enter the null password in the password field")
public void enter_the_null_password_in_the_username_field() {
	driver.findElement(By.xpath("//*[@name='password']")).sendKeys("") ; 
    
}



}
