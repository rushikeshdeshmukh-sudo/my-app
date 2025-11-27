package com.example.APP_MY;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;


import java.util.List;
import java.util.Random;


public class Formfill {


	    
	
	
	 // Read links from Excel
	 public static List<String> getLinksFromExcel(String filePath) throws Exception {
	        List<String> links = new ArrayList<>();

	        FileInputStream fis = new FileInputStream(new File(filePath));
	        Workbook workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheetAt(0);

	        int rows = sheet.getLastRowNum();

	        for (int i = 1; i <= rows; i++) {
	            Row row = sheet.getRow(i);
	            if (row == null) continue;

	            Cell cell = row.getCell(0);
	            if (cell == null) continue;

	            String url = cell.getStringCellValue().trim();
	            if (!url.isEmpty()) {
	                links.add(url);
	            }
	        }

	        workbook.close();
	        return links;
	    }

	    // Fill form
	    public static void fillForm(WebDriver driver) throws Exception {

	        // **SCROLL TO <h3>Enquire Now>**
	        try {
	            WebElement enquireNow = driver.findElement(
	                    By.xpath("//h3[contains(text(),'Enquire Now')]")
	            );

	            ((JavascriptExecutor) driver).executeScript(
	                    "arguments[0].scrollIntoView({behavior:'smooth',block:'center'});",
	                    enquireNow
	            );

	            Thread.sleep(1500);
	            System.out.println("Scrolled to Enquire Now section");
	        } catch (Exception e) {
	            System.out.println("Enquire Now section not found on this page.");
	        }

	        // === FORM LOCATORS ===  
	        WebElement radioIndia = driver.findElement(By.id("country_11"));
	        radioIndia.click();
	        System.out.println("Clicked on Indian radio button");

	        Select dropdown = new Select(driver.findElement(By.id("00Na000000BA8F2")));

	        int total = dropdown.getOptions().size();

	        // Generate random number between 1 and total-1 (skips index 0)
	        Random r = new Random();
	        int randomIndex = r.nextInt(total - 1) + 1;
	        Select profileDropdown = new Select(driver.findElement(By.id("00N4Q00000BaoK2")));

	        int optionCount = profileDropdown.getOptions().size();   // renamed from total → optionCount

	        // Random index (skip index 0 = "Profile")
	        Random random = new Random();
	        int index = random.nextInt(optionCount - 1) + 1; // random between 1 and optionCount-1

	        profileDropdown.selectByIndex(index);

	        System.out.println("Selected Profile: " + profileDropdown.getOptions().get(index).getText());


	        // Select the random option
	        dropdown.selectByIndex(randomIndex);
	        Select queryType = new Select(driver.findElement(By.id("00N4Q00000BmEO0")));

	        int optionCount12 = queryType.getOptions().size();  

	        Random random12 = new Random();

	        // This dropdown has no placeholder, so random from 0 to optionCount-1
	        int index1 = random.nextInt(optionCount);

	        queryType.selectByIndex(index1);

	        System.out.println("Selected Query Type: " + queryType.getOptions().get(index).getText());
	        String[] names = {
	                "Aarav", "Vivaan", "Aditya", "Arjun", "Reyansh",
	                "Ishaan", "Shaurya", "Atharv", "Ayaan", "Krishna",
	                "Diya", "Anaya", "Myra", "Aadhya", "Siya",
	                "Samaira", "Ira", "Isha", "Kavya", "Riya"
	        };

	        Random r1 = new Random();
	        String randomName = names[r.nextInt(names.length)];

	        driver.findElement(By.id("first_name")).sendKeys(randomName);

	        System.out.println("Entered Name: " + randomName);



	        System.out.println("Selected State: " + dropdown.getOptions().get(randomIndex).getText());
	        String[] lastNames = {
	                "Sharma", "Verma", "Patel", "Gupta", "Singh",
	                "Yadav", "Khan", "Deshmukh", "Kulkarni", "Chavan",
	                "Joshi", "Nair", "Shetty", "Reddy", "Mehta",
	                "Goyal", "Bansal", "Pawar", "Shinde", "Jadhav"
	        };

	        Random r2 = new Random();
	        String randomLastName = lastNames[r.nextInt(lastNames.length)];

	        driver.findElement(By.id("last_name")).sendKeys(randomLastName);

	        System.out.println("Entered Last Name: " + randomLastName);
	        
	        String mobile = "9168086996";   // ← your fixed number

	        driver.findElement(By.id("mobile")).sendKeys(mobile);

	        System.out.println("Entered Mobile: " + mobile);
	        Thread.sleep(20000); // wait 20 seconds
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

	     // Click on GET OTP button
	        driver.findElement(By.id("getOtpBtn")).click();
	        System.out.println("Clicked GET OTP");

	        // Wait for OTP entry (manual)
	        Thread.sleep(20000); // wait 20 seconds
	        WebElement email = driver.findElement(By.id("email"));
	        email.clear();
	        email.sendKeys("rushikesh.deshmukh@evolutionco.com");
	        System.out.println("email id>>rushikesh.deshmukh@evolutionco.com");



	        // Submit
	        WebElement submitBtn = driver.findElement(By.id("btnSubmit"));
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();", submitBtn);

	    }

	    public static void main(String[] args) throws Exception {

	        // Set path to ChromeDriver
	        System.setProperty("webdriver.chrome.driver",
	                "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Read links from Excel
	        List<String> links = getLinksFromExcel("/home/evolutionco/Downloads/link-automation.xlsx");

	        // Loop through each link and fill the form
	        for (String url : links) {
	            System.out.println("Opening: " + url);

	            driver.get(url);
	            Thread.sleep(1500);

	            fillForm(driver);

	            System.out.println("✔ Form submitted for: " + url);
	        }
	    }}
	
