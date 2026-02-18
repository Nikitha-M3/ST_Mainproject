package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Cart {
	public WebDriver  driver;
	
	@FindBy(xpath="//img[@src=\"/images?src=%2Fassets%2Fcatalog%2F8463%2F7341%2Fbowl-yellow.jpg&w=300&q=75\"]") WebElement select;
	@FindBy(xpath="//button[text()='White']") WebElement colour;
	//@FindBy(xpath="//input[@id=\"field-qty\"]") WebElement quatity;
	@FindBy(xpath="//button[text()=\"ADD TO CART\"]") WebElement cart;
	
	public Cart(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void click() {
		select.click();
	}
	public void click1() {
		colour.click();
	}
	/*public void enter_quatity(int qty) {
        Select s=new Select(quatity);
		s.selectByIndex(qty);
	}*/
	public void click2() {
		cart.click();
	}

}
