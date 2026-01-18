package baseframe;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM {

	//page object model (POM) is BASE Framework
	//It is used to store xpath in one class and then call all that xpath in other class.
	
	private WebDriver d;
	
	
	//parameterized constructor

	POM(WebDriver d)
	{
		this.d=d;
		PageFactory.initElements(d,this);
	}

	
	
	//@findby is predefined annotation from org.openqa.selenium package.
	//it is used to store xpath in the obj of webelement.
@FindBy 	(xpath="//input[@placeholder='Username']")
	WebElement username;


@FindBy (xpath="//input[@placeholder='Password']")
	WebElement password;

@FindBy (xpath="(//button[contains(.,'Login')])")
	WebElement Loginbutton;

@FindBy (xpath="//a[contains(.,'PIM')]")	
WebElement pIMElement;

@FindBy (xpath="//button[contains(.,'Add')]")
WebElement addbutton;


@FindBy (xpath="//input[@name='firstName']")
WebElement firstnameElement;

@FindBy (xpath="//input[@name='middleName']")
WebElement middlenameElement;

@FindBy (xpath="//input[@name='lastName']")
WebElement lastnameElement;



@FindBy (css="input[type='file']")
WebElement imageupload;

@FindBy (xpath="//button[contains(.,'Save')]")
WebElement savebuttonElement;
	
	
	
}
