package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	public WebDriver driver;
	@FindBy(xpath="//a[@href=\"https://demo.evershop.io/account/login\"]") WebElement icon;
	@FindBy(xpath="//input[@name=\"email\"]") WebElement email;
	@FindBy(xpath="//input[@name=\"password\"]") WebElement password;
	@FindBy(xpath="//button[text()='Sign In']") WebElement signin;
	
	public Login(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click() {
		icon.click();
	}
	
	
	public void enter_email(String mail) {
		email.sendKeys(mail);
	}
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	public void click1() {
		signin.click();
	}

}
