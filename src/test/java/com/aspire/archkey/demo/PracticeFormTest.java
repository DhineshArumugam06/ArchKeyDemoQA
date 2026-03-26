package com.aspire.archkey.demo;
import com.microsoft.playwright.*;
import org.testng.annotations.*;
import com.aspire.archkey.demosite.pages.*;

public class PracticeFormTest {
	
	private Playwright playwright;
	private Browser browser;
	private BrowserContext context;
	private Page page;
	
	@BeforeClass
	
	public void setUp() {
		System.out.println("Step1: BeforeAll entered");
		
		playwright = Playwright.create();
		System.out.println("Step2: Playwright created");
		
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
		System.out.println("Step3: Browser launched");
	}
	
	@BeforeMethod
	
	public void createPage() {
		System.out.println("BeforeEach is running");
		context = browser.newContext();
		page = context.newPage();
	}
	
	
	
	@AfterClass
	
	
	public void tearDown() {
		browser.close();
		playwright.close();
		
	}
	
	@Test
	
	public void testPracticeForm() {
		
		System.out.println("Test Started");
		
		
		
		page.navigate("https://demoqa.com");
		
		ToolsQA toolsQA = new ToolsQA(page);
		toolsQA.getformsCard().click();
		
		Forms forms = new Forms(page);
		forms.getPracticeFormLink().click();
		
		PracticeForm practiceForm = new PracticeForm(page);
		
		practiceForm.getFirstName("John");
		practiceForm.getLastName("Deo");
		
		practiceForm.getEmail("johhndeo@abc.com");
		practiceForm.selectGender("male");
		practiceForm.getMobile("9876543210");
		
		practiceForm.setDateOfBirth("Jun", "1991", "6");
		
		practiceForm.getSubjects("Maths");
		practiceForm.selectHobby("Sports");
		practiceForm.getUploadFile("C:\\Users\\dhinesh.arumugam\\Downloads\\afta_playwright_java_jan_2026\\src\\test\\resources\\test_document.docx");
		System.out.println("File Upload Sucessfully");
		
		practiceForm.getCurrentAddress("Ambattur, Chennai");
		practiceForm.getStateDropdown("#state", "#react-select-3-input", "Haryana");
		practiceForm.getCityDropdown("Karnal");
		
		practiceForm.getSubmitButton();
		
	}

}
