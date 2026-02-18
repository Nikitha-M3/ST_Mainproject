package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Register {
	
	public WebDriver driver;
	
	@FindBy(xpath="//a[@href=\"https://demo.evershop.io/account/login\"]") WebElement icon;
	@FindBy(xpath="//a[text()='Create an account']") WebElement create;
	@FindBy(xpath="//input[@name=\"full_name\"]") WebElement fullname;
	@FindBy(xpath="//input[@name=\"email\"]") WebElement email;
	@FindBy(xpath="//input[@name=\"password\"]") WebElement password;
	@FindBy(xpath="//button[text()='Sign Up']") WebElement signup;
	
	public Register(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click() {
		icon.click();
	}
	
	public void click1() {
		create.click();
	}
	public void enter_name(String name) {
		fullname.sendKeys(name);
	}
	public void enter_email(String mail) {
		email.sendKeys(mail);
	}
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	public void click2() {
		signup.click();
	}
	

}
