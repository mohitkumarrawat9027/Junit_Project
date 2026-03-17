package util;

import com.microsoft.playwright.*;

public class BrowserConnect {

	public static Page startBrowser() {
		
		Playwright pw=Playwright.create();
		
		Browser browser=pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		BrowserContext context=browser.newContext();
     
		return context.newPage();
	}

}
