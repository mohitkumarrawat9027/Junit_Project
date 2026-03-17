package pages;

import static org.junit.Assert.assertTrue;

import com.microsoft.playwright.*;

public class SearchPage {
	
	Page page;
	
	public SearchPage(Page page) {
		this.page=page;
	}

	public void negativeValidation(String brand) {
		page.locator("(//a[normalize-space()='Mobile Covers'])[3]").click();
		page.locator("//input[@id='search-bar-cover-page']").fill(brand);	
		Locator results=page.locator("//div[@id='frame']");
		for(int i=0;i<results.count();i++) {
			if(results.nth(i).isVisible()) {
				assertTrue(results.nth(i).locator("//button/a").textContent().trim().equals(brand));
			}	
		}
		page.evaluate("document.querySelectorAll('a[target=\"_blank\"]').forEach(a => a.removeAttribute('target'))");
		page.locator(String.format("//a[normalize-space()='%s']", brand)).click();
		
	}
	
}
