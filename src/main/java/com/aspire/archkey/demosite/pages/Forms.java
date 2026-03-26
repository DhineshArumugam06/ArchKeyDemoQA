package com.aspire.archkey.demosite.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object Model for the Tools QA page.
 
 */
public class Forms {

    private final Page page;

    
    // locator for the left menu
    private final Locator practiceFormLink;
     
    /**
     * Constructor initializes all locators once
          */
    public Forms(Page page) {
        this.page = page;

        // Locator for left nav menu by using Contains text XPath
        this.practiceFormLink = page.locator(
                "//span[contains(text(),'Practice')]");
      }

    /**
     * Action method
     *  
     */
    public Locator getPracticeFormLink() {
        return practiceFormLink;
    }

	    
       
}