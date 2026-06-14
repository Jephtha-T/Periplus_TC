package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_01 {

    WebDriver driver;

    @BeforeClass
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.periplus.com/");
    }

    @AfterClass
    public void cleanup(){
        driver.quit();
    }

    @Test
    public void TestLogin() throws InterruptedException {
        Thread.sleep(1000); //Website Login
        driver.findElement(By.id("nav-signin-text")).click();
        Thread.sleep(1000);
        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("jephtha909@gmail.com");
        WebElement pass = driver.findElement(By.name("password"));
        pass.sendKeys("Test_Case");
        driver.findElement(By.id("button-login")).click();
        Thread.sleep(2000);
        String lname = driver.findElement(By.id("nav-signin-text")).getText();
        Assert.assertEquals(lname, "Jephtha");
        //Item Purchase
        WebElement search = driver.findElement(By.id("filter_name_desktop"));
        search.sendKeys("meditations" + Keys.ENTER);
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("Meditations")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button[onclick*='willAddtoCart']")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("#show-your-cart > a[href*='checkout/cart']")).click();
        Thread.sleep(3000);
        String citem = driver.findElement(By.cssSelector("p.product-name.limit-lines a")).getText();
        Assert.assertTrue(citem.contains("Meditations"));
    }
}
