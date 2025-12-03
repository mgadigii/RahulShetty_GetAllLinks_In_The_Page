import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class Test_GetlinkCount {

    @Test
    public void TestLinkCount() {
        // Your test code to get link count goes here
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("http://qaclickacademy.com/practice.php");
        int TotalLinks = driver.findElements(By.tagName("a")).size();
        System.out.println(TotalLinks);
        // get all the links in the bottom section of the page

        WebElement bottomSection = driver.findElement(By.id("gf-BIG"));
        int linkCounts_AtBottom = bottomSection.findElements(By.tagName("a")).size();
        System.out.println(linkCounts_AtBottom);

        // get only first column of links in the bottom section

        WebElement firstclolumn = bottomSection.findElement(By.xpath("//table/tbody/tr/td/ul[1]"));
        int Links_firstcolumn = firstclolumn.findElements(By.tagName("a")).size();
        System.out.println(Links_firstcolumn);
        String clickonlink = Keys.chord(Keys.CONTROL,Keys.ENTER);
        String Title="";
        for (int i = 0; i < Links_firstcolumn; i++)
        {
            firstclolumn.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);

        }

        Set<String> wh = driver.getWindowHandles();
        Iterator<String> it = wh.iterator();
        while (it.hasNext())
        {
            driver.switchTo().window(it.next());
            Title = driver.getTitle();
            System.out.println(Title);
        }




    }
}
