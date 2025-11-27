package com.example.APP_MY;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Branch {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.get( "https://devops.evolutionco.in/nextgen/student-batch/create");
        driver.manage().window().maximize();

        // Login
        WebElement emailField = driver.findElement(By.xpath("//input[@name='email']"));
        emailField.sendKeys("admin@evolutionco.com");

        WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
        passwordField.sendKeys("123456789");

        WebElement signInButton = driver.findElement(By.xpath("//input[@type='submit']"));
        signInButton.click();

        driver.get("https://devops.evolutionco.in/nextgen/student-batch/create");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));


		// 1. Click the dropdown
        WebElement branchDropdown = driver.findElement(
                By.xpath("//div[contains(@class,'nice-select') and .//span[text()='Select Branch']]")
        );
        branchDropdown.click();
        
        WebElement marolOption = driver.findElement(
                By.xpath("//li[text()='Marol']")
        );
        marolOption.click();
        
        WebElement departmentDropdown = driver.findElement(
                By.xpath("//span[text()='Select Department']")
        );
        departmentDropdown.click();
        Thread.sleep(100);
        WebElement marolDept = driver.findElement(
                By.xpath("//li[@data-value='60' and text()='Marol Test Deparment 1']")
        );
        marolDept.click();
        
        WebElement programDropdown = driver.findElement(
              By.xpath("//span[text()='Select Program']")       );
       programDropdown.click();
       
       WebElement option = wait.until(
    		    ExpectedConditions.elementToBeClickable(
    		        By.xpath("//li[@data-value='59']")
    		    )
    		);
    		option.click();
    		
    		WebElement dropdown = wait.until(
    			    ExpectedConditions.elementToBeClickable(
    			        By.xpath("//div[contains(@class,'nice-select') and contains(@class,'primary_select')]")
    			    )
    			);
    			((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);

    			// Click Marol Semester 1
    			WebElement semesterOption = wait.until(
    			    ExpectedConditions.elementToBeClickable(
    			        By.xpath("//li[@data-value='148']")
    			    )
    			);
    			((JavascriptExecutor) driver).executeScript("arguments[0].click();", semesterOption);



	}

}
