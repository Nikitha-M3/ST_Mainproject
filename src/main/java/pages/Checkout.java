package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout {
	public WebDriver driver;
	
	@FindBy(xpath="//div[@class=\"mini__cart__wrapper relative flex justify-center items-center\"]") WebElement icon;
	@FindBy(xpath="//button[text()=\"Checkout\"]") WebElement checkout;
	@FindBy(xpath="//input[@placeholder=\"Full name\"]") WebElement fname;
	@FindBy(xpath="//input[@placeholder=\"Telephone\"]") WebElement phone;
	@FindBy(xpath="//input[@placeholder=\"Address\"]") WebElement adds;
	@FindBy(xpath="//input[@placeholder=\"City\"]") WebElement city;
	@FindBy(xpath="//span[text()='Country']") WebElement country;
	@FindBy(xpath="//span[text()='Province']") WebElement province;
	@FindBy(xpath="//input[@id=\"field-shippingAddress.postcode\"]") WebElement postcode;
	@FindBy(xpath="//div[@data-slot=\"item-content\"][1]") WebElement method;
	@FindBy(xpath="//label[text()=\"Same as shipping address\"]") WebElement ship;
	@FindBy(xpath="//span[text()=\"Cash On Delivery\"]") WebElement cod;
	@FindBy(xpath="//div[@class=\"checkout-button-section mt-6\"]") WebElement done;
	
	
	public Checkout(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void click() {
		icon.click();
	}
	public void click1() {
		checkout.click();
	}
	public void enter_name(String name) {
		fname.sendKeys(name);
	}
	public void enter_num(String num) {
		phone.sendKeys(num);
	}
	public void addrs(String addr) {
		adds.sendKeys(addr);
	}
	public void enter_city(String cityname) {
		city.sendKeys(cityname);
	}
	public void enter_country(String coun) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(country)).click();
		country.click();

        //Select s=new Select(country);
		//s.selectByVisibleText(coun);
	}
	
	public void enter_province(String pro) {
		WebDriverWait waitt = new WebDriverWait(driver, Duration.ofSeconds(30));
		waitt.until(ExpectedConditions.elementToBeClickable(province)).click();
		province.click();
        //Select s=new Select(province);
		//s.selectByVisibleText(pro);
	}
	public void pc(String code) {
		postcode.sendKeys(code);
	}
	public void click2() {
		method.click();
	}
	public void click3() {
		ship.click();
	}
	public void click4() {
		cod.click();
	}
	public void click5() {
		done.click();
	}


}
