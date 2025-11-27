package new1;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Tapform {



	    // Read URLs from Excel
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
	            if (!url.isEmpty()) links.add(url);
	        }

	        workbook.close();
	        return links;
	    }

	    // Form fill method
	    public static void fillForm(WebDriver driver) throws Exception {

	        // Scroll to Enquire Now (if present)
	        try {
	            WebElement enquireNow = driver.findElement(By.xpath("//h3[contains(text(),'Enquire Now')]"));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", enquireNow);
	            Thread.sleep(1500);
	        } catch (Exception e) {
	            System.out.println("Enquire Now not found");
	        }

	        // Radio button
	        driver.findElement(By.id("country_11")).click();

	        // State dropdown
	        Select state = new Select(driver.findElement(By.id("00Na000000BA8F2")));
	        int randomState = new Random().nextInt(state.getOptions().size() - 1) + 1;
	        state.selectByIndex(randomState);

	        // Profile
	        Select profile = new Select(driver.findElement(By.id("00N4Q00000BaoK2")));
	        int randomProfile = new Random().nextInt(profile.getOptions().size() - 1) + 1;
	        profile.selectByIndex(randomProfile);

	        // Query
	        Select query = new Select(driver.findElement(By.id("00N4Q00000BmEO0")));
	        int randomQuery = new Random().nextInt(query.getOptions().size());
	        query.selectByIndex(randomQuery);

	        // Name
	        String[] names = {"Aarav","Vivaan","Aditya","Riya","Ira","Kavya","Jadhav","Anaya"};
	        String name = names[new Random().nextInt(names.length)];
	        driver.findElement(By.id("first_name")).sendKeys(name);

	        // Last name
	        String[] lastNames = {"Sharma","Patel","Yadav","Khan","Deshmukh","Kulkarni","Joshi"};
	        String lastName = lastNames[new Random().nextInt(lastNames.length)];
	        driver.findElement(By.id("last_name")).sendKeys(lastName);

	        // Mobile
	        driver.findElement(By.id("mobile")).sendKeys("9168086996");

	        Thread.sleep(20000); // wait for manual OTP

	        // Get OTP
	        driver.findElement(By.id("getOtpBtn")).click();

	        Thread.sleep(20000); // wait for OTP

	        // Email
	        WebElement email = driver.findElement(By.id("email"));
	        email.clear();
	        email.sendKeys("rushikesh.deshmukh@evolutionco.com");

	        // Submit
	        WebElement submitBtn = driver.findElement(By.id("btnSubmit"));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);

	        System.out.println("Form submitted!");
	    }

	    public static void main(String[] args) throws Exception {

	        System.setProperty("webdriver.chrome.driver",
	                "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

	        // Read links
	        List<String> links = getLinksFromExcel("/home/evolutionco/Downloads/link-automation.xlsx");

	        // Loop through links
	        for (String url : links) {

	            WebDriver driver = new ChromeDriver();    // NEW BROWSER ✔
	            driver.manage().window().maximize();

	            System.out.println("Opening: " + url);
	            driver.get(url);

	            // Fill Form
	            try {
	                fillForm(driver);
	                System.out.println("✔ Completed: " + url);
	            } catch (Exception e) {
	                System.out.println("❌ Error at: " + url);
	            }

	            driver.quit();   // CLOSE BROWSER ✔
	            Thread.sleep(2000);
	        }

	        System.out.println("All forms submitted!");
	    }
	}

	


