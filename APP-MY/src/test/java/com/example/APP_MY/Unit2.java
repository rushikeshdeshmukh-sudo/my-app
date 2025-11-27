package com.example.APP_MY;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Unit2 {

	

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
		        driver.get("https://stg-dbit.nxgnconnect.com/lesson/create");
	            driver.get("https://stg-dbit.nxgnconnect.com/lesson/create");
		        Thread.sleep(2000); // simple wait for page load

		        // Select Faculty
		        WebElement facultyDropdown = driver.findElement(By.xpath("//*[@id='select_faculty_div']/div[1]/span"));
		        facultyDropdown.click();

		        WebElement facultyOption = driver.findElement(By.xpath("//li[text()='Don Bosco Panaji Goa']"));
		        facultyOption.click();

		        // Select Department
		        WebElement departmentDropdown = driver.findElement(By.xpath("//*[@id='select_department_div']/div[1]/span"));
		        departmentDropdown.click();
Thread.sleep(1000);
WebElement departmentOption = driver.findElement(By.xpath("//li[text()='computer science eco']"));
departmentOption.click();

WebElement programDropdown = driver.findElement(By.xpath("//*[@id='select_program_div']/div[1]/span"));
programDropdown.click();
Thread.sleep(1000);

WebElement programOption = driver.findElement(By.xpath("//li[@class='option' and text()='Test']"));
programOption.click();
WebElement semesterDropdown = driver.findElement(By.xpath("//*[@id='select_semester_div']/div[1]/span"));
semesterDropdown.click();
Thread.sleep(500); // short wait for options to appear

// Click the option
WebElement semesterOption = driver.findElement(By.xpath("//li[contains(@class,'option') and text()='TEST SEMESTER']"));
semesterOption.click();

WebElement subjectropdown = driver.findElement(By.xpath("//*[@id=\"select_subject_div\"]/div[1]"));
subjectropdown.click();
Thread.sleep(500); // short wait for options to appear

// Click the option
WebElement subjectOption = driver.findElement(By.xpath("//li[contains(@class,'option') and text()='TEST A']"));
subjectOption.click();
//*[@id="select_subject_div"]/div[1]
WebElement unitInput = driver.findElement(By.xpath("//input[@placeholder='Unit No.']"));
unitInput.sendKeys("01");
WebElement unitNameInput = driver.findElement(By.xpath("//input[@placeholder='Unit Name']"));
unitNameInput.sendKeys("Introduction to Selenium");
WebElement lecturesPlanned = driver.findElement(By.xpath("//input[@placeholder='Lecture Planned']"));
lecturesPlanned.sendKeys("05");
WebElement learningOutcomes = driver.findElement(By.xpath("//textarea[@placeholder='Learning Outcomes']"));
learningOutcomes.sendKeys("Understand Selenium basics");
WebElement saveButton = driver.findElement(By.xpath("//button[@id='submitButton']"));
saveButton.click();


		        // Done
		      // driver.quit();
		    }
		

	}


