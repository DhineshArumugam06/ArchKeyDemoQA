package com.aspire.archkey.demosite.pages;

import com.microsoft.playwright.*;

/**
 * Page Object Model for the Tools QA page.
 
 */
public class ToolsQA {

    private final Page page;

    
    // page containing multiple cards
    private final Locator crdElements;
    private final Locator crdForms;
    private final Locator crdAlerts;
    private final Locator crdWidgets;
    private final Locator crdInteractions;
    private final Locator crdBookStore;
    
    /**
     * Constructor initializes all locators once
          */
    public ToolsQA(Page page) {
        this.page = page;

        // Locator for all the cards by unique style like text, attribute and class combination
        this.crdElements = page.locator(
                "//h5[text()='Elements']");
        this.crdForms = page.locator("//h5[contains(text(),'Forms')]");
        this.crdAlerts = page.locator("//h5[text()='Alerts, Frames & Windows']");
        this.crdWidgets = page.locator("div.card-body:has-text('Widgets')");
        this.crdInteractions = page.locator("//h5[contains(text(),'Interactions')]");
        this.crdBookStore = page.locator("div.card-body:has-text('Book Store Applicatuon')");

      }

    /**
     * Retrieves the cards of ToolsQA.
     * 
     * @return Locators of the cards.
     */
    public Locator getElementsCard() {
        return crdElements;
    }
    
    public Locator getformsCard() {
        return crdForms;
    }
    
    public Locator getAlertsCard() {
        return crdAlerts;
    }
    
    public Locator getWidgetsCard() {
        return crdWidgets;
    }
    
    public Locator getInteractionsCard() {
        return crdInteractions;
    }
    
    public Locator getBookStoreCard() {
        return crdBookStore;
    }

	
    
}