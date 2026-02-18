package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Filter {
	public WebDriver  driver;
	@FindBy(xpath="//a[text()='Shop Now'][1]") WebElement select;
	@FindBy(xpath="//label[text()='Black']") WebElement colour;
	
	public Filter(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void click() {
		select.click();
	}
	public void click1() {
		colour.click();
	}

}
