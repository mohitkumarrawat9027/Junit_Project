package pages;

import com.microsoft.playwright.*;
import static org.junit.Assert.assertTrue;
public class CartPage {
	
	Page page;
	
	public CartPage(Page page) {
		this.page=page;
	}
     
	public void openCart() {
		page.locator("//a[@id='cart-icon-bubble']").click();
		page.waitForTimeout(200);
	}
	 
	public void checkProductAddition(String s) {
		String[] material=s.split(",");
		Locator items=page.locator("//table[@class='cart-items']/tbody/tr");
		int n=items.count();
		for(int i=0;i<n;i++) {
			assertTrue(items.nth(i).isVisible());
			assertTrue(items.nth(i).locator("//td[@class='cart-item__details']/dl/div/dd").textContent().trim().equals(material[n-i-1]));
		}

	}
	
	public void printProductDetails() {
		Locator items=page.locator("//table[@class=\"cart-items\"]/tbody/tr");
		int n=items.count();
		for(int i=0;i<n;i++) {
			String productLink=items.nth(i).locator("//td[@class='cart-item__details']/a").getAttribute("href");
			String productPrice=items.nth(i).locator("//td[@class='cart-item__details']/div[@class='product-option']").textContent();
			String productMaterial=items.nth(i).locator("//td[@class='cart-item__details']/dl/div/dd").textContent();
			
	        System.out.println("Link: "+productLink);
	        System.out.println("Material: "+productMaterial);
	        System.out.println("Price: "+productPrice);
	        System.out.println("-------------------------");
		}
		}
	}

