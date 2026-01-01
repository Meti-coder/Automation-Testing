package com.modus.usingexcel;

import com.modus.utility.ExcelUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class TestFinacle_CA_UsingXL {
    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://modus.ad.modus.com:34000/fininfra/ui/SSOLogin.jsp");
        driver.manage().window().maximize();

        driver.findElement(By.id("details-button")).click();
        driver.findElement(By.id("proceed-link")).click();

        String xlpath = System.getProperty("user.dir") + "\\testdata\\data.xlsx";

        String username = ExcelUtils.getCellData(xlpath, "Sheet1", 1, 0);
        String password = ExcelUtils.getCellData(xlpath, "Sheet1", 1, 1);

        driver.switchTo().frame(0);
        driver.findElement(By.xpath("//input[@id='usertxt']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@id='passtxt']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@id='Submit']")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='menuSelect']")).sendKeys("HOAACCA");
        driver.findElement(By.xpath("//*[@id=\"menuSelect_popup0\"]")).click();

    }
}
