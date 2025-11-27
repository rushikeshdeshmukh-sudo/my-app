package new1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Mailtest {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.google.com");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.id("identifierId")
		));
		emailField.sendKeys("rushikesh.deshmukh@evolutionco.com");

		driver.findElement(By.xpath("//span[text()='Next']")).click();

		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.name("Passwd")
		));
		passwordField.sendKeys("Rushikesh96@");

		driver.findElement(By.xpath("//span[text()='Next']")).click();

		// Go to Gmail Inbox

		// Wait for Inbox page to load
		wait.until(ExpectedConditions.titleContains("Inbox"));
		System.out.println("Gmail inbox loaded successfully");

		driver.get("https://mail.google.com/mail/u/0/#inbox");


	

		List<String> expectedNames = Arrays.asList(
			    "Aarav", "Vivaan", "Aditya", "Arjun", "Reyansh",
			    "Ishaan", "Shaurya", "Atharv", "Ayaan", "Krishna",
			    "Diya", "Anaya", "Myra", "Aadhya", "Siya",
			    "Samaira", "Ira", "Isha", "Kavya", "Riya"
			);


			// Get the first 15 emails in the inbox
			List<WebElement> emails = wait.until(ExpectedConditions
			        .visibilityOfAllElementsLocatedBy(By.cssSelector("tr.zA")));

			int totalToCheck = Math.min(emails.size(), 15);

			for (int i = 0; i < totalToCheck; i++) {

			    // Refresh list because DOM changes after clicking email
			    emails = driver.findElements(By.cssSelector("tr.zA"));

			    System.out.println("\n==============================");
			    System.out.println("Opening Mail #" + (i + 1));
			    System.out.println("==============================");

			    // Click each mail one by one
			    emails.get(i).click();

			    // Wait for mail body
			    WebElement mailBody = wait.until(ExpectedConditions.visibilityOfElementLocated(
			            By.cssSelector("div.a3s.aiL")
			    ));

			    String mailText = mailBody.getText();

			    // Verify required names in this mail
			    for (String name : expectedNames) {
			        if (mailText.contains(name)) {
			            System.out.println("PASS | " + name + " is present in mail " + (i + 1));
			        } else {
			            System.out.println("FAIL | " + name + " is NOT present in mail " + (i + 1));
			        }
			    }

			    // Go back to inbox
			    driver.navigate().back();

			    // Wait for inbox to reload
			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("tr.zA")));
			}

		    }
		

		    }
		

		
	


