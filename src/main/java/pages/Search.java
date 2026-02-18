package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Search {
	public WebDriver driver;
	
	@FindBy(xpath="//a[@href=\"#\"]") WebElement search;
	@FindBy(xpath="//input[@placeholder='Search']") WebElement value;
	
	
	public Search(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click() {
		search.click();
	}
	public void search(String values) {
		value.sendKeys(values);
	}
	

}
