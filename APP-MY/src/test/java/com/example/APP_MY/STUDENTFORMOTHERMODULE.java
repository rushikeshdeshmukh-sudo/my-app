package com.example.APP_MY;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class STUDENTFORMOTHERMODULE {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();


	        // 🔹 Step 1: Login to NXGN
	        driver.get("https://devops.evolutionco.in/nextgen/student-admission");

	        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("admin@evolutionco.com");
	        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456789");
	        driver.findElement(By.xpath("//input[@type='submit']")).click();

//	        // 🔹 Step 2: Navigate to Education Detail tab
	        driver.get("https://devops.evolutionco.in/nextgen/student-admission");
//	        WebElement dateField = driver.findElement(By.id("admission_date"));
//	        ((JavascriptExecutor) driver).executeScript("arguments[0].value='2025-06-01';", dateField);
//
//      WebElement rollNumber = driver.findElement(By.xpath("//input[@id='roll_number']"));
//        rollNumber.sendKeys("1001");
//
//	        WebElement firstName = driver.findElement(By.xpath("//input[@id='first_name']"));
//	        firstName.sendKeys("Rushikesh");
//
//	        WebElement lastName = driver.findElement(By.xpath("//input[@id='last_name']"));
//	        lastName.sendKeys("Deshmukh");
//
//	        WebElement phone = driver.findElement(By.xpath("//input[@id='phone_number']"));
//	        phone.sendKeys("9876543210");
//
//	        WebElement email = driver.findElement(By.xpath("//input[@id='email_address']"));
//	        email.sendKeys("rushikesh.deshmukh@example.com");
	        
//	        WebElement guardianTab = wait.until(ExpectedConditions.elementToBeClickable(
//	        	    By.xpath("//a[contains(text(), 'Parents') or contains(text(), 'Guardian Info')]")
//	        	));
//	        	guardianTab.click();
//	        	WebElement fatherName = driver.findElement(By.id("fathers_name"));
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].value='Ramesh Patil';", fatherName);
//
//	        	WebElement fatherEmail = driver.findElement(By.id("fathers_email"));
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].value='ramesh.patil@gmail.com';", fatherEmail);
//
//	        	WebElement fatherPhone = driver.findElement(By.id("fathers_phone"));
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].value='9876543210';", fatherPhone);
//	        	WebElement motherName = driver.findElement(By.id("mothers_name"));
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].value='Sunita Patil';", motherName);
//
//	        	WebElement motherEmail = driver.findElement(By.id("mothers_email"));
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].value='sunita.patil@gmail.com';", motherEmail);
//
//	        	WebElement motherPhone = driver.findElement(By.id("mothers_phone"));
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].value='9876543211';", motherPhone);
//	        	
//	        	WebElement guardianRelation = wait.until(
//	        	        ExpectedConditions.visibilityOfElementLocated(
//	        	                By.xpath("//span[text()='Relation with Guardian']")
//	        	        )
//	        	);
//	        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", guardianRelation);
//	        	WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
//	        		    By.xpath("//span[text()='Relation with Guardian']/..")
//	        		));
//
//	        		// Click dropdown
//	        		dropdown.click();
//
//	        		// Select 'Father' option
//	        		WebElement fatherOption = wait.until(ExpectedConditions.elementToBeClickable(
//	        		    By.xpath("//li[text()='Father']")
//	        		));
//	        		fatherOption.click();
//	        		
//	        		
//	        		WebElement fatherElement = driver.findElement(By.xpath("//label[contains(text(),'Father Name')]"));
//
//	                // Scroll into view
//	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", fatherElement);
//
//	                // Optional: click
//	                fatherElement.click();
       	        		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        		WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(
	        		    By.xpath("//a[text()='Current Education Info']")
	        		));
	        		tab.click();



	        		// Locate the hidden input field
	        		WebElement hiddenElement = driver.findElement(By.name("un_academic_id_multi[]"));

	        		// Set the value of the hidden field
	        		((JavascriptExecutor) driver).executeScript("arguments[0].value = 'new_value';", hiddenElement);

	        		// Trigger change event (if needed by JS scripts)
	        		((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('change'));", hiddenElement);




  
	}

}
