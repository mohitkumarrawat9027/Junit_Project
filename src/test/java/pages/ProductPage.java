package pages;

import com.microsoft.playwright.*;

public class ProductPage {
	
    Page page;
	
	public ProductPage(Page page) {
		this.page=page;
	}

	public void brandClick(String model) {
		page.locator(String.format("//div[@class='brand-name-main'][normalize-space()='%s']",model)).click();
		}
	
	public void firstProductClick() {
		page.locator("//li[@class='grid__item scroll-trigger animate--slide-in'][1]").click();
	}
	
	public void selectProductAndAdd(String material){
		page.locator(String.format("//text()[normalize-space()='%s']/parent::label",material)).click();
		page.waitForTimeout(200);
		if(page.locator("//span[normalize-space()='Add to cart']/parent::button").isEnabled())
		  {
			page.locator("//span[normalize-space()='Add to cart']/parent::button").click();
			}
		else
		{
		 System.out.println(material+" is sold out");
		}
		page.waitForSelector("//button[@class='drawer__close']");
		page.locator("//button[@class='drawer__close']").click();	
	}
}
