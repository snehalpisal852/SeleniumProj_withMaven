package bdd;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import javax.swing.plaf.basic.BasicRadioButtonMenuItemUI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Signupform {
	
	
	WebDriver d;
	String url ="https://www.facebook.com/r.php?entry_point=login";

@Given("user is on sign up page of facebook")
	public void user_is_on_sign_up_page_of_facebook() throws InterruptedException{
	    // Write code here that turns the phrase above into concrete actions
	    d= new ChromeDriver();
	    d.get("https://www.facebook.com/r.php?entry_point=login");
Thread.sleep(2000);
}

	@When("user will enter firstname in firstname field")
	public void user_will_enter_firstname_in_firstname_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions

     d.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Snehal");
     Thread.sleep(2000);
	}

	@And("user will enter surname in surname field")
	public void user_will_enter_surname_in_surname_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@aria-label='Surname']")).sendKeys("Jadhav");
		Thread.sleep(2000);
		}

	@When("user will select DOB field")
	public void user_will_select_dob_field() throws InterruptedException{
	    // Write code here that turns the phrase above into concrete actions
		new Select(d.findElement(By.xpath("//select[@title='Day']"))).selectByVisibleText("7");
		new Select(d.findElement(By.xpath("//select[@id='month']"))).selectByVisibleText("Jul");
		new Select(d.findElement(By.xpath("//select[@id='year']"))).selectByVisibleText("1998");
		
		

		}

	@And("user will select gender option")
	public void user_will_select_gender_option() throws InterruptedException{
	    // Write code here that turns the phrase above into concrete actions
	
	d.findElement(By.xpath("//label[contains(.,'Female')]")).click();
	
	
	}
	
	
	

	@When("user will enter email address in email address field")
	public void user_will_enter_email_address_in_email_address_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("snehalpisal852@gmail.com");
	     Thread.sleep(2000);	
	     }

	@And("user will enter new password in new password field")
	public void user_will_enter_new_password_in_new_password_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@aria-label='New password']")).sendKeys("Skyblue@2025");
		Thread.sleep(2000);	
		}

	@Then("user will click on Signup button")
	public void user_will_click_on_signup_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
		Thread.sleep(2000);
		
	}


}
