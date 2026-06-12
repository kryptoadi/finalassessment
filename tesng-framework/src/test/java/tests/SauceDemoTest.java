package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
@Listeners(listeners.TestListener.class)
public class SauceDemoTest extends BaseTest{
	@Test(dataProvider="loginData",dataProviderClass=utilities.DataProviders.class,retryAnalyzer=utilities.RetryAnalyzer.class)
	public void completeCheckout(String username,String password) throws Exception
	{
		LoginPage login=new LoginPage(driver);
		login.login(username,password);
		ProductPage product=new ProductPage(driver);
		product.addProduct();
		Thread.sleep(3000);
		product.openCart();
		System.out.println(driver.getCurrentUrl());

		CartPage cart=new CartPage(driver);
		cart.clickCheckout();
		CheckoutPage checkout=new CheckoutPage(driver);
		checkout.finishOrder();
		Assert.assertTrue(driver.getPageSource().contains("Thank you for your order"));
	}
	

}
