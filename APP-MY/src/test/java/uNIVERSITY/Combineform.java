package uNIVERSITY;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Combineform {
	

	 public static List<String> getLinksFromExcel(String filePath) throws Exception {

	        List<String> links = new ArrayList<>();


	        FileInputStream fis = new FileInputStream(filePath);
	        Workbook workbook = WorkbookFactory.create(fis);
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
	        fis.close();
	        return links;
	    }

	    // Fill NXGN form
	    public static void fillForm(WebDriver driver) throws Exception {

	        try {
	            WebElement enquireNow = driver.findElement(By.xpath("//h3[contains(text(),'Enquire Now')]"));
	            ((JavascriptExecutor) driver).executeScript(
	                    "arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", enquireNow
	            );
	            Thread.sleep(1500);
	        } catch (Exception e) {
	            System.out.println("Enquire Now not found.");
	        }

	        driver.findElement(By.id("country_11")).click();

	        Select state = new Select(driver.findElement(By.id("00Na000000BA8F2")));
	        int totalStates = state.getOptions().size();
	        int randomStateIndex = new Random().nextInt(totalStates - 1) + 1;
	        state.selectByIndex(randomStateIndex);

	        Select profile = new Select(driver.findElement(By.id("00N4Q00000BaoK2")));
	        int totalProfiles = profile.getOptions().size();
	        int randomProfileIndex = new Random().nextInt(totalProfiles - 1) + 1;
	        profile.selectByIndex(randomProfileIndex);

	        Select queryType = new Select(driver.findElement(By.id("00N4Q00000BmEO0")));
	        int queryCount = queryType.getOptions().size();
	        int randomQueryIndex = new Random().nextInt(queryCount);
	        queryType.selectByIndex(randomQueryIndex);

	        String[] names = {
	                "Aarav test", "Vivaan test", "Aditya test", "Arjun test", "Reyansh test",
	                "Ishaan test", "Shaurya test", "Atharvtest", "Ayaantest", "Krishna test",
	                "Diya test", "Anaya test", "Myra test", "Aadhya test", "Siya test",
	                "Samaira test", "Ira test", "Isha test", "Kavya test", "Riya test"
	        };

	        String randomName = names[new Random().nextInt(names.length)];
	        driver.findElement(By.id("first_name")).sendKeys(randomName);

	        String[] lastNames = {
	                "Sharma", "Verma", "Patel", "Gupta", "Singh",
	                "Yadav", "Khan", "Deshmukh", "Kulkarni", "Chavan",
	                "Joshi", "Nair", "Shetty", "Reddy", "Mehta",
	                "Goyal", "Bansal", "Pawar", "Shinde", "Jadhav"
	        };

	        String randomLastName = lastNames[new Random().nextInt(lastNames.length)];
	        driver.findElement(By.id("last_name")).sendKeys(randomLastName);

	        driver.findElement(By.id("mobile")).sendKeys("9168086996");

	        Thread.sleep(20000); // wait for OTP entry

	        driver.findElement(By.id("getOtpBtn")).click();

	        Thread.sleep(20000);

	        WebElement email = driver.findElement(By.id("email"));
	        email.clear();
	        email.sendKeys("rushikesh.deshmukh@evolutionco.com");

	        WebElement submit = driver.findElement(By.id("btnSubmit"));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
	    }

	    // Gmail verification
	    public static void verifyEmails(WebDriver driver) throws Exception {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

	        driver.get("https://mail.google.com");

	        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
	        emailField.sendKeys("rushikesh.deshmukh@evolutionco.com");

	        driver.findElement(By.xpath("//span[text()='Next']")).click();

	        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd")));
	        passwordField.sendKeys("Rushikesh96@");

	        driver.findElement(By.xpath("//span[text()='Next']")).click();

	        wait.until(ExpectedConditions.titleContains("Inbox"));

	        driver.get("https://mail.google.com/mail/u/0/#inbox");

	        List<String> expectedNames = Arrays.asList(
	        		  "Aarav test", "Vivaan test", "Aditya test", "Arjun test", "Reyansh test",
		                "Ishaan test", "Shaurya test", "Atharvtest", "Ayaantest", "Krishna test",
		                "Diya test", "Anaya test", "Myra test", "Aadhya test", "Siya test",
		                "Samaira test", "Ira test", "Isha test", "Kavya test", "Riya test"
	        );

	        List<WebElement> emails = wait.until(
	                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("tr.zA"))
	        );

	        int mailsToCheck = Math.min(15, emails.size());

	        for (int i = 0; i < mailsToCheck; i++) {

	            emails = driver.findElements(By.cssSelector("tr.zA")); // Refresh DOM

	            System.out.println("\n===== Opening mail #" + (i + 1) + " =====");

	            emails.get(i).click();

	            WebElement body = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.a3s.aiL"))
	            );

	            String mailText = body.getText();

	            for (String name : expectedNames) {
	                if (mailText.contains(name)) {
	                    System.out.println("PASS | " + name + " present");
	                } else {
	                    System.out.println("FAIL | " + name + " NOT found");
	                }
	            }

	            driver.navigate().back();
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("tr.zA")));
	        }
	    }

	    // MAIN FLOW
	    public static void main(String[] args) throws Exception {

	        System.setProperty("webdriver.chrome.driver",
	                "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        List<String> links = getLinksFromExcel("/home/evolutionco/Downloads/link-automation.xlsx");

	        for (String url : links) {

	            System.out.println("\n==============================");
	            System.out.println("Opening URL: " + url);
	            System.out.println("==============================");

	            driver.get(url);
	            Thread.sleep(2000);

	            fillForm(driver);

	            System.out.println("✔ Form submitted → Checking Gmail");

	            verifyEmails(driver);

	            System.out.println("✔ Gmail verification completed\n");
	        }
	}}


