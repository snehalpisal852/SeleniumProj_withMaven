package baseframe;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class mainclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver d = new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(12000);
		d.manage().window().maximize();
		POM p= new POM (d);
		
		p.username.sendKeys("Admin");
		
		p.password.sendKeys("admin123");
		
		p.Loginbutton.click();
		Thread.sleep(12000);
		
		p.pIMElement.click();
		Thread.sleep(2000);
		p.addbutton.click();
		Thread.sleep(2000);
		
		//imageupload
		File  f= new File("C:\\Users\\sneha\\OneDrive\\Pictures\\download.jpg");
	//File is predefined class from java.io package.	
		p.imageupload.sendKeys(f.getAbsolutePath());
		Thread.sleep(7000);
				
				
		p.firstnameElement.sendKeys("Snehal");
		Thread.sleep(2000);
		p.middlenameElement.sendKeys("Vasant");
		Thread.sleep(2000);
		p.lastnameElement.sendKeys("Pisal");
		Thread.sleep(2000);
	
		p.savebuttonElement.click();		
		Thread.sleep(2000);
		
		
		
		
		
		
		
	}

}
