package bdd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Linkldein {
     WebDriver d;
     String url ="https://www.linkedin.com/login";
     
     
	@Given("user is on login page of linkedin")
	public void user_is_on_login_page_of_linkedin() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	d=new ChromeDriver();
	d.get("https://www.linkedin.com/login");
	Thread.sleep(2000);
	}

	@When("user will enter email or phone number  in username  field")
	public void user_will_enter_email_or_phone_number_in_username_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	  
	
	

	d.findElement(By.xpath("//input[@id='username']")).sendKeys("rj1421997@gmail.com");
	Thread.sleep(2000);

	}
	
	

	@And("user will enter Password in Password field")
	public void user_will_enter_password_in_password_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions

	

		
		d.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("Rhoit@1404");
	Thread.sleep(2000);
	
	}

	@Then("user will click on Sign in button")
	public void user_will_click_on_sign_in_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions

	d.findElement(By.xpath("//button[@aria-label='Sign in']")).click();
	Thread.sleep(2000);

	
	}
	
	
}
