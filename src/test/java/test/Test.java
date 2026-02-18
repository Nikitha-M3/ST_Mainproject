package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;


import base.Base;
import pages.Cart;
import pages.Checkout;
import pages.Filter;
import pages.Login;
import pages.Register;
import pages.Search;

public class Test extends Base {
	@org.testng.annotations.Test(priority = 0)
	public void test1() {
		test= extent.createTest("Registration Verified");
		Register r= new Register(driver);

		r.click();
		r.click1();
		r.enter_name("nikitha");
		r.enter_email("niki1234@gmail.com");
		r.enter_password("1234567");
		r.click2();
	}
	@org.testng.annotations.Test(priority = 1)
	public void test2() {
		test= extent.createTest("Login Verified");
		Login l=new Login(driver);
		l.click();
		String acturl =driver.getCurrentUrl();

		String Expurl="https://demo.evershop.io/account/login";

		Assert.assertEquals(acturl, Expurl);
		l.enter_email("niki123@gmail.com");
		l.enter_password("1234567");
		l.click1();
	}
		

	@org.testng.annotations.Test(priority = 3)
	public void test3() throws InterruptedException {
		test= extent.createTest("Add to cart Verified");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				Cart c= new Cart(driver);
		Thread.sleep(1000);
		c.click();
		c.click1();
		//c.enter_quatity(2);
		
		c.click2();
		boolean actual =driver.findElement(By.xpath("//button[text()='ADD TO CART']")).isDisplayed();
		Assert.assertTrue(actual);
		
  
	}

	@org.testng.annotations.Test(priority = 5)
	public void test4() throws InterruptedException {
		test= extent.createTest("Search Verified");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Search s=new Search(driver);
		Thread.sleep(1000);
		
		s.click();
		boolean button=driver.findElement(By.xpath("//a[@href='#']")).isDisplayed();
		AssertJUnit.assertTrue(button);
		s.search("ceramic");
	}
	
/*	@org.testng.annotations.Test(priority = 4)
	public void test5() throws InterruptedException {
		test= extent.createTest("Checkout Verified");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Checkout co=new Checkout(driver);
		Thread.sleep(1000);
		co.click();
		co.click1();
		co.enter_name("nikitha");
		co.enter_num("9985754710");
		co.addrs("abcd");
		co.enter_city("khd");
		co.enter_country("United States");
		Thread.sleep(1000);
		co.enter_province("Alaska");
		co.pc("90001");
		co.click2();
		co.click3();
		co.click4();
		co.click5();
		
	}*/
	
	@org.testng.annotations.Test(priority = 4)
	public void test6() throws InterruptedException {
		test= extent.createTest("Product filter Verified");
		Filter f= new Filter(driver);
		Thread.sleep(1000);
		f.click();
		String acturl =driver.getCurrentUrl();

		String Expurl="https://demo.evershop.io/accessories";

		Assert.assertEquals(acturl, Expurl);
		f.click1();
		
	}

}
