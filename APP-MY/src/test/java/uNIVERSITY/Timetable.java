package uNIVERSITY;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Timetable {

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
	        driver.get("https://stg-dbit.nxgnconnect.com/university/academics/class-routine");
      driver.get("https://stg-dbit.nxgnconnect.com/university/academics/class-routine");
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

//Click the option
WebElement semesterOption = driver.findElement(By.xpath("//li[contains(@class,'option') and text()='TEST SEMESTER']"));
semesterOption.click();

//WebElement subjectropdown = driver.findElement(By.xpath("//*[@id=\"select_subject_div\"]/div[1]"));
//subjectropdown.click();
//Thread.sleep(500); // short wait for options to appear
//
////Click the option
//WebElement subjectOption = driver.findElement(By.xpath("//li[contains(@class,'option') and text()='TEST A']"));
//subjectOption.click();

WebElement semesterLabel = driver.findElement(By.xpath("//*[@id=\"select_semester_label_div\"]/div[1]/span"));
semesterLabel.click();
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@data-value='105']")));

// Click the specific semester label
driver.findElement(By.xpath("//li[@data-value='105']")).click();

WebElement Section  = driver.findElement(By.xpath("//*[@id=\"select_section_div\"]/div[1]/span"));
Section.click();
Thread.sleep(500); // short wait for options to appear

////Click the option
WebElement SectionOption = driver.findElement(By.xpath("//li[@data-value='69']"));
SectionOption.click();

//driver.findElement(By.xpath("//li[@data-value='69']")).click();

driver.findElement(By.xpath("//*[@id='search_student']/div[2]/button")).click();
Thread.sleep(500); // short wait for options to appear

((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");

driver.findElement(By.xpath("//button[@id=\"addRowBtn\"]")).click();
driver.findElement(By.xpath("//*[@id=\"row_3\"]/td[1]/div/div/span")).click();
//Locate the container (scrollable div)
WebElement container = driver.findElement(By.xpath("//*[@id='show_routine']/form/div[1]"));

//Locate the option inside the container
WebElement option = container.findElement(By.xpath(".//li[@data-value='308']"));

//Scroll into view
//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);

//Click the option
//option.click();

driver.findElement(By.xpath("//*[@id=\"row_3\"]/td[1]/div/div/ul/li[2]")).click();

//Optiona: click after scroll

driver.findElement(By.id("classRoutineSubmitButton")).click();


WebElement startTime = driver.findElement(By.name("routine[3][start_time]"));
((JavascriptExecutor) driver).executeScript("arguments[0].value='02:00 PM';", startTime);
WebElement endTime = driver.findElement(By.name("routine[3][end_time]"));
((JavascriptExecutor) driver).executeScript("arguments[0].value='02:30 PM';", endTime);

Thread.sleep(500); // short wait for options to appear

driver.findElement(By.xpath("//button[@id='classRoutineSubmitButton']")).click();

	}

}
