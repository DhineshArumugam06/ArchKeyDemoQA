package com.aspire.archkey.demosite.pages;

import com.microsoft.playwright.*;
import java.nio.file.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

/**
 * Page Object Model for the Tools QA page.
 
 */
public class PracticeForm {

    private final Page page;

    
    // page containing multiple cards
    private final Locator txtFirstName;
    private final Locator txtLastName;
    private final Locator txtEmail;
    private final Locator rdoGenderMale;
    private final Locator rdoGenderFemale;
    private final Locator rdoGenderOthers;
    private final Locator txtMobile;
    private final Locator dateOfBirthCalender;
    private final Locator txtSubject;
    private final Locator chkHobbySports;
    private final Locator chkHobbyReading;
    private final Locator chkHobbyMusic;
    private final Locator uploadFile;
    private final Locator txtCurrentAddress;
    private final Locator drpState;
    private final Locator drpCity;
    private final Locator btnSubmit;
    
    /**
     * Constructor initializes all locators once
          */
    public PracticeForm(Page page) {
        this.page = page;
       

        // Locator for all the elements by using different XPath options
        this.txtFirstName = page.locator(
                "//input[@id='firstName']");
        this.txtLastName = page.locator("//input[@id='lastName']");
        this.txtEmail = page.locator("//input[@id='userEmail']");
        this.rdoGenderMale = page.locator("//label[text()='Male']");
        this.rdoGenderFemale = page.locator("//label[text()='Female']");
        this.rdoGenderOthers = page.locator("//label[contains(text()='Other')]");
        this.txtMobile = page.locator("//input[@id='userNumber']");
        this.dateOfBirthCalender = page.locator("//input[@id='dateOfBirthInput']");
        this.txtSubject = page.locator("//input[@id='subjectsInput']");
        this.chkHobbySports = page.locator("//label[text()='Sports']");
        this.chkHobbyReading = page.locator("//label[text()='Reading']");
        this.chkHobbyMusic = page.locator("//label[contains(text()='Music')]");
        this.uploadFile = page.locator("//input[@id='uploadPicture']");
        this.txtCurrentAddress = page.locator("//textarea[@class='form-control' and @id='currentAddress']");
        this.drpState = page.locator("//div[@id='state']//div[contains(text(),'Haryana')]");
        this.drpCity = page.locator("//div[@id='city']//div[contains(text(),'Karnal')]");
        this.btnSubmit = page.locator("//button[@id='submit']");
        

      }

    /**
     * Action methods based on type of elements
     */
    public void getFirstName(String fName) {
        txtFirstName.fill(fName);
    }
    
    public void getLastName(String lName) {
        txtLastName.fill(lName);
    }
    public void getEmail(String eMail) {
        txtEmail.fill(eMail);
    }
    
    public void selectGender(String gender) {
    	switch(gender.toLowerCase()) {
    	case "male": rdoGenderMale.click(); break;
    	case "female": rdoGenderFemale.click(); break;
    	case "other": rdoGenderOthers.click(); break;
    	}
    }
    
    public void getMobile(String number) {
        txtMobile.fill(number);
    }
    public void setDateOfBirth(String month, String year, String day) {
        dateOfBirthCalender.click();
        
        Locator monthDropDown = page.locator(".react-datepicker__month-select");
        monthDropDown.waitFor();
        String monthValue = getMonthValue(month);
        monthDropDown.selectOption(monthValue);
        
        Locator yearDropDown = page.locator(".react-datepicker__year-select");
        yearDropDown.selectOption(year);
        
        String dayFormatted = day.length() == 1? "0" + day : day;
        
              
        Locator daycell = page.locator(".react-datepicker__day--0" + dayFormatted + ":not(.react-datepicker__day--outside-month)");
        daycell.click();
        
    }
    
    public void getSubjects(String subject) {
        txtSubject.fill(subject);
        txtSubject.press("Enter");
    }
    
    public void selectHobby(String hobby) {
    	switch (hobby.toLowerCase()) {
    	case "sports": chkHobbySports.click(); break;
    	case "reading": chkHobbyReading.click(); break;
    	case "music": chkHobbyMusic.click(); break;
    	}
    }
    public void getUploadFile(String filePath) {
        uploadFile.setInputFiles(Paths.get(filePath));
    }
    
    public void getCurrentAddress(String address) {
        txtCurrentAddress.fill(address);
    }
    
    public void getStateDropdown(String dropdownSelector, String inputSelector, String value) {
    	page.locator(dropdownSelector).click();
    	//wait for input box
    	Locator inputBox = page.locator(inputSelector);
    	inputBox.waitFor();
    	//type value
    	inputBox.fill(value);
    	//select matching option (dynamic)
    	Locator option = page.locator("div[id*='react-select-3-option']").filter(new Locator.FilterOptions().setHasText(value));
    	option.waitFor();
    	option.click();
    }
    
    public void getCityDropdown(String city) {
    	//wait till city filed is enabled
    	Locator cityDropdown = page.locator("#city");
    	cityDropdown.waitFor();
    	//click city dropdown
    	cityDropdown.click();
    	//Wait for input
    	Locator input = page.locator("#react-select-4-input");
    	input.waitFor();
    	//Type city
    	input.fill(city);
    	
    	//select matching option (dynamic)
    	Locator option = page.locator("div[id*='react-select-4-option']").filter(new Locator.FilterOptions().setHasText(city));
    	option.waitFor();
    	option.first().click();
    }
    public void getSubmitButton() {
        btnSubmit.click();
    }
    
    private String getMonthValue(String month) {
    	if (month == null) {
    		throw new IllegalArgumentException("Month cannot be null");
    	}
    	switch (month.toLowerCase()) {
    	case "jan" : return "0";
    	case "feb" : return "1";
    	case "mar" : return "2";
    	case "apr" : return "3";
    	case "may" : return "4";
    	case "jun" : return "5";
    	case "jul" : return "6";
    	case "aug" : return "7";
    	case "sep" : return "8";
    	case "oct" : return "9";
    	case "nov" : return "10";
    	case "dec" : return "11";
    	default: throw new IllegalArgumentException("Invalid Month: " + month);
    	}
    }
    
}