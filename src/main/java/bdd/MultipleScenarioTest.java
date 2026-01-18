package bdd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultipleScenarioTest {

	
	WebDriver d;
	String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@Given("We are on login page")
	public void we_are_on_login_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions  
	
		d=new ChromeDriver();
		d.get(url);
		Thread.sleep(8000);
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
	
	}

	@When("will enter valid username is username field")
	public void will_enter_valid_username_is_username_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	    Thread.sleep(2000);
	}

	@And("will enter valid password in password field")
	public void will_enter_valid_password_in_password_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		  d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		    Thread.sleep(2000);
		    
	}

	@Then("will click on login button")
	public void will_click_on_login_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   d.findElement(By.xpath("//button[contains(.,'Login')]")).click();
	   Thread.sleep(2000);
	   d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
		
	}

	@When("we will mouse hover on admin option")
	public void we_will_mouse_hover_on_admin_option() throws InterruptedException {

		
	    // Write code here that turns the phrase above into concrete actions
	    Actions a=new Actions(d);
	    
	    WebElement admin=d.findElement(By.xpath("//a[contains(.,'Admin')]"));
	    a.moveToElement(admin).perform();
	Thread.sleep(2000);
	}
	
	

	@And("we  will mouse hover on PIM  option")
	public void we_will_mouse_hover_on_pim_option() throws InterruptedException {

		
		
	    // Write code here that turns the phrase above into concrete actions
	   
		new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'PIM')]"))).perform();
		Thread.sleep(2000);
	}

	@When("we will  mouse hover on leave option")
	public void we_will_mouse_hover_on_leave_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("(//a[contains(.,'Leave')])[1]"))).perform();	
	}

	@And("we will mouse hover on Time option")
	public void we_will_mouse_hover_on_time_option() {
	    // Write code here that turns the phrase above into concrete actions
	  
	new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'Time')]"))).perform();
	
		
	}

	@Then("we will mouse hover on Recruitment option")
	public void we_will_mouse_hover_on_recruitment_option() {
	    // Write code here that turns the phrase above into concrete actions
	new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'Recruitment')]"))).perform();  
	}

	@When("we will navigate to PIM option and click on add button")
	public void we_will_navigate_to_pim_option_and_click_on_add_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   d.findElement(By.xpath("//a[contains(.,'PIM')]")).click(); //PIM OPtion
	   Thread.sleep(15000);
	   d.findElement(By.xpath("//button[contains(.,'Add')]")).click(); //Add button
	   Thread.sleep(23000);
	}

	@And("^we will enter (.*) in firstname field$")
	public void we_will_enter_snehal_in_firstname_field(String fname) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	
		d.findElement(By.xpath("//input[@name='firstName']")).sendKeys(fname);
	    Thread.sleep(2000);
	}

	@When("^we will enter (.*) in middlename field$")
	public void we_will_enter_rohit_in_middlename_field(String mname) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	d.findElement(By.xpath("//input[@name='middleName']")).sendKeys(mname);
	Thread.sleep(2000);
	}

	@And("^we will enter (.*) in lastname field$")
	public void we_will_enter_jadhav_in_lastname_field(String lname) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	d.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lname);
	Thread.sleep(2000);
	}

	@Then("we will click on save button")
	public void we_will_click_on_save_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	d.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(7000);
	d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
	
	 d.findElement(By.xpath("//a[contains(.,'PIM')]")).click(); //PIM OPtion
	   Thread.sleep(5000);
	   d.findElement(By.xpath("//button[contains(.,'Add')]")).click(); //Add button
	}
	
	
	
}
