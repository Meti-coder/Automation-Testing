package com.modus.finacle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestFinacle {

    public static void main(String[] args) throws InterruptedException{
        //launch(open) the chrome
        WebDriver driver=new ChromeDriver();

        //tells the browser to open this URL

        driver.get("https://modus.ad.modus.com:34000/fininfra/ui/SSOLogin.jsp");



        //makes the browser window full screen
        driver.manage().window().maximize();



        driver.findElement(By.id("details-button")).click();
        driver.findElement(By.id("proceed-link")).click();

        // 1) Switch to log in frame (adjust index or name as per your app)
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));

        driver.switchTo().frame(0);

        driver.findElement(By.name("usertxt")).sendKeys("IND107");
        driver.findElement(By.name("passtxt")).sendKeys("mod@123");

        driver.findElement(By.id("Submit")).click();

        String expectedUrl = "https://modus.ad.modus.com:34000/fininfra/ui/SSOLogin.jsp";
        if(driver.getCurrentUrl().equals(expectedUrl)) {
            System.out.println("Login Test Passed!");
        } else {
            System.out.println("Login Test Failed!");
        }

//        driver.findElement(By.xpath("//img[@alt='Logout']/parent::a")).click();


//        driver.quit();
    }

}
