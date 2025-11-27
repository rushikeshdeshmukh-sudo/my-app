package new1;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OPTRIPRO {
	public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String baseUrl = "https://iastaging.legrand.co.in";

        // Queue for crawling (duplicates allowed)
        Queue<String> toVisit = new LinkedList<>();

        // Start from home page
        toVisit.add(baseUrl + "/");

        // Limit crawl (avoid infinite loop)
        int maxPages = 400;
        int visitedCount = 0;

        while (!toVisit.isEmpty() && visitedCount < maxPages) {

            String url = toVisit.poll();
            visitedCount++;

            try {
                System.out.println("\n🔍 Visiting: " + url);

                driver.get(url);
                Thread.sleep(2000);

                // ==================================
                // 1️⃣ Check if page contains "OPTRIPRO"
                // ==================================
                String source = driver.getPageSource().toUpperCase();

                if (source.contains("OPTRIPRO")) {
                    System.out.println("❌ FOUND WRONG PRODUCT TEXT 'OPTRIPRO' ON PAGE:");
                    System.out.println(url);
                } else {
                    System.out.println("✔ No wrong text on this page.");
                }

                // ==================================
                // 2️⃣ Collect clickable internal links
                // ==================================
                List<WebElement> anchors = driver.findElements(By.tagName("a"));

                for (WebElement a : anchors) {
                    String link = a.getAttribute("href");

                    if (link == null) continue;
                    if (!link.startsWith(baseUrl)) continue;
                    if (link.contains("tel:") || link.contains("mailto:")) continue;

                    toVisit.add(link);  // ✔ duplicates allowed
                }

            } catch (Exception e) {
                System.out.println("⚠ Error visiting: " + url);
            }
        }

        driver.quit();

        System.out.println("\n===============================");
        System.out.println("✔ WEBSITE SCAN COMPLETED");
        System.out.println("===============================");
    }
}
