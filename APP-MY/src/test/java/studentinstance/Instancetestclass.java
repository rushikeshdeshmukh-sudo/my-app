package studentinstance;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Instancetestclass {

	

		    public static void main(String[] args) throws InterruptedException {
		    	System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

		        WebDriver driver = new ChromeDriver();
		        driver.get("https://stg-dbit.nxgnconnect.com/lesson/create");
		        driver.manage().window().maximize();

		        // Login
		        WebElement emailField = driver.findElement(By.xpath("//input[@name='email']"));
		        emailField.sendKeys("admin@evolutionco.com");

		        WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
		        passwordField.sendKeys("123456789");

		        WebElement signInButton = driver.findElement(By.xpath("//input[@type='submit']"));
		        signInButton.click();
		   

		        driver.manage().window().maximize();
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Navigate to the URL
		        driver.get("https://stg-dbit.nxgnconnect.com/student-instance/create");
		        driver.get("https://stg-dbit.nxgnconnect.com/student-instance/create");

		        WebElement branchDropdown = driver.findElement(By.xpath("//div[@class='nice-select primary_select form-control']"));
		        branchDropdown.click();
		       
		        WebElement option = driver.findElement(By.xpath("//li[@data-value='21' and text()='Don Bosco Panaji Goa']"));
		        option.click();
		        WebElement deptDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("//div[@class='nice-select primary_select form-control' and .//span='Select Department']")));
		        deptDropdown.click();

		        // Step 2: Select the required department
		        WebElement option1 = wait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("//li[@data-value='57' and normalize-space()='Eco DND']")
		        ));
		        option1.click();
		        WebElement programDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		        	    By.xpath("//div[@class='nice-select primary_select form-control' and .//span='Select Program']")));
		        	programDropdown.click();

		        	// Step 2: Select the option
		        	WebElement option2 = wait.until(ExpectedConditions.elementToBeClickable(
		        	    By.xpath("//li[@data-value='54' and normalize-space()='DND program']")));
		        	option2.click();

		        	WebElement semesterDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		        		    By.xpath("//div[@class='nice-select primary_select form-control' and .//span='Select Semester']")));
		        		semesterDropdown.click();

		        		// Step 2: Click the option
		        		WebElement option3 = wait.until(ExpectedConditions.elementToBeClickable(
		        		    By.xpath("//li[@data-value='144' and normalize-space()='DND semester']")));
		        		option3.click();
		        		WebElement deptDropdown2 = wait.until(ExpectedConditions.elementToBeClickable(
		        			    By.xpath("//div[@class='nice-select primary_select form-control' and .//span='Select Department']")));
		        			deptDropdown2.click();

		        			// Step 2 – Select option
		        			WebElement option4 = wait.until(ExpectedConditions.elementToBeClickable(
		        			    By.xpath("//li[@data-value='22' and normalize-space()='Computer Engineering']")));
		        			option4.click();
		        			// Student UID
		        			WebElement studentUID = driver.findElement(By.xpath("//input[@placeholder='Student UID']"));
		        			studentUID.sendKeys("STU123454");

		        			// First Name
		        			WebElement firstName = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		        			firstName.sendKeys("John4");

		        			// Last Name
		        			WebElement lastName = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		        			lastName.sendKeys("Doe");

		        			// Email Address
		        			WebElement email = driver.findElement(By.xpath("//input[@placeholder='Email Address']"));
		        			email.sendKeys("john.doe4@test.com");

		        			WebElement PhoneNumber  = driver.findElement(By.xpath("//input[@placeholder='Phone Number']"));
		        			PhoneNumber.sendKeys("9999999994");
		        			
		        			WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
		        			        By.id("submitButton")));
		        			saveBtn.click();
		        			// =========================
		        			// VERIFY RECORD IN LIST
		        			// =========================

		        			// Wait for page to redirect to the listing page
		        			wait.until(ExpectedConditions.urlContains("/student-instance"));

		        			// Wait until table is visible
		        			WebElement tableBody = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        			        By.xpath("//div[@class='table_warpper_inner']")));
		        			

		        			Thread.sleep(2000);

		        			String expectedName = "John Doe4";
		        			String expectedEmail = "john.doe4@test.com";
		        			String expectedPhone = "9999999994";

		        			boolean recordFound = false;

		        			List<WebElement> rows = driver.findElements(By.xpath("//div[@class='table_warpper_inner']"));

		        			for (WebElement row : rows) {
		        			    String rowData = row.getText();

		        			    if (rowData.contains(expectedName) &&
		        			        rowData.contains(expectedEmail) &&
		        			        rowData.contains(expectedPhone)) {

		        			        System.out.println("✔ SUCCESS: Record found in list: " + rowData);
		        			        recordFound = true;
		        			        break;
		        			    }
		        			}

		        			if (!recordFound) {
		        			    System.out.println("❌ ERROR: Student record NOT found in the list!");
		        			}


		     

		     

		        System.out.println("Form submitted successfully!");
		    }
		

	}

