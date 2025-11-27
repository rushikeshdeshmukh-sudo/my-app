package uNIVERSITY;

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

public class Mailform {{
	System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	// Names you want to verify
	List<String> scriptNames = Arrays.asList("Rushikesh", "Harnoor", "Sneha", "Amit");



	// Click on Recent 15 mails
	driver.findElement(By.xpath("//button[contains(text(),'Recent 15 Mail')]")).click();

	// Wait until emails are visible
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	        By.cssSelector(".mail-row")
	));

	// Get all mail subjects or mail content from UI
	List<WebElement> emails = driver.findElements(By.cssSelector(".mail-row"));

	// Store all mail text in one list
	List<String> mailTexts = new ArrayList<>();
	for (WebElement email : emails) {
	    mailTexts.add(email.getText());
	}

	// Verify if script names exist in any mail
	for (String name : scriptNames) {
	    boolean isPresent = mailTexts.stream()
	            .anyMatch(text -> text.contains(name));

	    if (isPresent) {
	        System.out.println(name + " is PRESENT in the recent 15 mails.");
	    } else {
	        System.out.println(name + " is NOT present in the recent 15 mails.");
	    }
	}

	}

}
