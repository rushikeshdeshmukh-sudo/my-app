package com.example.APP_MY;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Addstaff {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.get("https://devops.evolutionco.in/nextgen/add-staff");
        driver.manage().window().maximize();

        // Login
        WebElement emailField = driver.findElement(By.xpath("//input[@name='email']"));
        emailField.sendKeys("admin@evolutionco.com");

        WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
        passwordField.sendKeys("123456789");

        WebElement signInButton = driver.findElement(By.xpath("//input[@type='submit']"));
        signInButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://devops.evolutionco.in/nextgen/add-staff");

        // Scroll to bring the form into view
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        // WAIT for staff ID field
        WebElement staffId = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='staff_id']"))
        );

        staffId.sendKeys("6415");

        // Branch dropdown
        WebElement branch = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='current' and text()='Select Branch']"))
        );
        js.executeScript("arguments[0].click();", branch);

        // Select Marol
        WebElement marol = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'Marol')]"))
        );
        js.executeScript("arguments[0].click();", marol);

        // First name
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='first_name']"))
        );
        firstName.sendKeys("Test");

        // Save button
        WebElement save = driver.findElement(By.xpath("//button[contains(text(),'Save Staff')]"));
        js.executeScript("arguments[0].click();", save);

        System.out.println("DONE");
	}

}
