package studenbatch;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Batch {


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
	        Thread.sleep(1000);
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
	    		
	    		WebElement semesterDropdown = wait.until(
	    			    ExpectedConditions.elementToBeClickable(
	    			        By.xpath("//span[@class='current' and contains(text(),'Select Semester')]")
	    			    )
	    			);

	    			((JavascriptExecutor) driver).executeScript("arguments[0].click();", semesterDropdown);
	    			WebElement marolSem1 = wait.until(
	    				    ExpectedConditions.elementToBeClickable(
	    				        By.xpath("//li[normalize-space()='Marol Semester 1']")
	    				    )
	    				);

	    				((JavascriptExecutor) driver).executeScript("arguments[0].click();", marolSem1);
	    				
	    				WebElement subjectType = wait.until(
	    					    ExpectedConditions.elementToBeClickable(
	    					        By.xpath("//div[contains(@class,'nice-select') and .//span[contains(text(),'Select Subject Type')]]")
	    					    )
	    					);

	    					((JavascriptExecutor) driver).executeScript("arguments[0].click();", subjectType);
	    					
	    					WebElement practical = wait.until(
	    						    ExpectedConditions.elementToBeClickable(
	    						        By.xpath("//li[contains(text(),'Practical')]")
	    						    )
	    						);
	    						((JavascriptExecutor) driver).executeScript("arguments[0].click();", practical);
	    						
	    						WebElement element = driver.findElement(By.xpath("//div[@class='ms-options-wrap']"));

	    						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	    						Thread.sleep(500);
	    						element.click();
//	    						Thread.sleep(500);
//	    						// open dropdown
//	    						WebElement dropdown = wait.until(
//	    						    ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='ms-options-wrap']"))
//	    						);
//	    						dropdown.click();
//	    				
	    						WebElement label = wait.until(
	    							    ExpectedConditions.elementToBeClickable(
	    							        By.xpath("//li[@data-search-term='Marol Subject 1 - Prac']//label")
	    							    )
	    							);
	    							label.click();
	    							
	    							WebElement assignmentType = wait.until(
	    							        ExpectedConditions.presenceOfElementLocated(
	    							                By.xpath("//span[contains(@class,'current') and contains(text(),'Assignment Type')]")
	    							        )
	    							);

	    							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", assignmentType);
	    							((JavascriptExecutor) driver).executeScript("arguments[0].click();", assignmentType);

	    							WebElement studentWise = wait.until(
	    								    ExpectedConditions.elementToBeClickable(
	    								        By.xpath("//li[@data-value='1' and contains(@class,'option')]")
	    								    )
	    								);
	    								studentWise.click();}}
//	    								// 1️⃣ Click on the dropdown to open it
//	    								WebElement studentDropdown = driver.findElement(By.xpath("//div[@id='ms-list-2']/button"));
//	    								studentDropdown.click();
//
//	    							
//	    								            WebElement dropdownButton = wait.until(ExpectedConditions.elementToBeClickable(
//	    								                    By.xpath("//div[@id='ms-list-2']//button")
//	    								            ));
//	    								            dropdownButton.click();
//
//	    								         // 1️⃣ Wait for the student list to appear
//	    								            wait.until(ExpectedConditions.visibilityOfElementLocated(
//	    								                    By.xpath("//ul[@class='infix_ul_lists']")
//	    								            ));
//
//	    								            // 2️⃣ Get all <li> elements representing students
//	    								            List<WebElement> students = driver.findElements(
//	    								                    By.xpath("//ul[@class='infix_ul_lists']/li")
//	    								            );
//
//	    								            System.out.println("Total students found: " + students.size());
//
//	    								            // 3️⃣ Loop through the list and get student names
//	    								            for (WebElement li : students) {
//	    								                try {
//	    								                    // Get the student name text inside the <label>
//	    								                    WebElement label1 = li.findElement(By.tagName("label1"));
//	    								                    String studentName = label1.getText().trim();
//	    								                    System.out.println(studentName);
//
//	    								                    // Optionally, click the checkbox
//	    								                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", label1);
//	    								                    wait.until(ExpectedConditions.elementToBeClickable(label1));
//	    								                    // label.click(); // Uncomment to select
//	    								                }
	    								                

	    								       
	    								        
	    								    
	    								


	    	
	    								


	    								       
		
	    								    
	    								

	    								
	    								
	    								





























	    							






	    					    

	    			
	    					




	    							




	    		

	    		


	    		
	


