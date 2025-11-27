package uNIVERSITY;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Formgmail {
	{
	   // CSV path
    String filePath = "/home/evolutionco/Downloads/link-automation.csv";

    // Read URLs from CSV file
    List<String> links = readCSV(filePath);

    // Launch browser
    WebDriver driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();

    // Test data
    String userName = "Automation Test";
    String userEmail = "yourtestemail@gmail.com";
    String gmailPassword = "yourpassword";

    for (String url : links) {

        System.out.println("Opening: " + url);
        driver.get(url);

        // Fill form fields (change locators as per your form)
        driver.findElement(By.id("name")).sendKeys(userName);
        driver.findElement(By.id("email")).sendKeys(userEmail);

        // Click Submit
        driver.findElement(By.id("btnSubmit")).click();

        // Open new tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://mail.google.com/");

        // Login Gmail
        driver.findElement(By.id("identifierId"))
                .sendKeys(userEmail, Keys.ENTER);

        driver.findElement(By.name("password"))
                .sendKeys(gmailPassword, Keys.ENTER);

        // Open first email
        WebElement firstMail = driver.findElement(By.cssSelector("tr.zA"));
        firstMail.click();

        // Verify email contains submitted name
        String mailBody = driver.findElement(By.cssSelector("div.a3s.aiL")).getText();

        if (mailBody.contains(userName)) {
            System.out.println("PASS ✔ Email contains submitted name: " + userName);
        } else {
            System.out.println("FAIL ✖ Name not found in email body");
        }

        // Close Gmail tab
        driver.close();

        // Switch back to main tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
    }

    driver.quit();
}

// Read CSV file (NO Workbook / NO POI)
public static List<String> readCSV(String filePath) {

    List<String> list = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

        String line;
        boolean skipHeader = true;

        while ((line = br.readLine()) != null) {

            if (skipHeader) {
                skipHeader = false;
                continue;
            }

            if (!line.trim().isEmpty()) {
                list.add(line.trim());
            }
        }

    } catch (IOException e) {
        e.printStackTrace();
    }

    return list;}}