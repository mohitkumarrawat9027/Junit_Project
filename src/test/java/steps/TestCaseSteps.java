package steps;

import com.microsoft.playwright.*;

import org.junit.Before;
import org.junit.Test;
import pages.*;
import util.*;

public class TestCaseSteps {
     Page page=BrowserConnect.startBrowser();

    HomePage homePage;
    SearchPage searchPage;
    ProductPage productPage;
    CartPage cartPage;

    @Before
    public void setupPages() {
        homePage = new HomePage(page);
        searchPage = new SearchPage(page);
        productPage = new ProductPage(page);
        cartPage = new CartPage(page);
    }

    @Test
     public void testCasekaroFlow() {

        String brand = "Apple";
        String model = "iPhone 16 Pro";
        String material = "Glass";

        // Step 1: Navigate
        homePage.navigate();

        // Step 2: Click Mobile Covers
        homePage.mobileCoversClick();

        // Step 3: Search brand
        homePage.searchButtonClickAndType(brand);

        // Step 4: Validate no other brands
        searchPage.negativeValidation(brand);

        // Step 5: Select model
        productPage.brandClick(model);

        // Step 6: Choose first product
        productPage.firstProductClick();

        // Step 7: Add product to cart
        productPage.selectProductAndAdd(material);

        // Step 8: Open cart
        cartPage.openCart();

        // Step 9: Validate items in cart
        cartPage.checkProductAddition(material);

        // Step 10: Print details
        cartPage.printProductDetails();
    }
}