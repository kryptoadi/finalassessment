package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement addCart;
	
	
	public void addProduct()
	{

		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
				wait.until(ExpectedConditions.elementToBeClickable(addCart));
		addCart.click();
		
	}
	public void openCart()
	{
		System.out.println(driver.getCurrentUrl());
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement cartIcon=wait.until(ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link")));
		cartIcon.click();
	}
	
}
