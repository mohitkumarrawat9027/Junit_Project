package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;

public class HomePage {
	
	Page page;
	
	public HomePage(Page page){
		this.page=page;
	}

	public void navigate() {
		page.navigate("https://casekaro.com/",new Page.NavigateOptions()
		        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
	}
	
	public void mobileCoversClick() {
		page.locator("//span[normalize-space()='Mobile Covers']").click();
	}
    
	public void searchButtonClickAndType(String brand) {
		page.locator("#shopify-section-sections--19082846863478__header > sticky-header > header > div > details-modal > details > summary > span > svg.modal__toggle-open.icon.icon-search").click();
		page.locator("//input[@id='Search-In-Modal']").fill(brand);
		page.keyboard().press("Enter");
	}
}

//page.locator(String.format())
