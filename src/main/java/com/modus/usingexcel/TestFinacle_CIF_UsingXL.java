package com.modus.usingexcel;

import com.modus.utility.ExcelUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.io.IOException;
import java.time.Duration;


public class TestFinacle_CIF_UsingXL {
    public static void main(String[] args) throws IOException, InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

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
        WebElement element = driver.findElement(By.id("appSelect"));
        Select select =new Select(element);
        //        select.selectByValue("CRMServer");
        select.selectByVisibleText("CRM");

        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert Message: " + alert.getText());
            alert.accept();
            System.out.println("Alert accepted successfully.");
        } catch (NoAlertPresentException e) {
            System.out.println("No alert appeared after dropdown selection.");
        }

        Thread.sleep(2000);

        String parentWindow = driver.getWindowHandle();

        // switch to child window
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }


        // perform actions in child
        driver.findElement(By.xpath("//td[@class='labelstxt'][contains(text(),'Normal')]//input[2]")).click();
        driver.findElement(By.xpath("//input[@name='submitBtn']")).click();

        // switch back to parent
        driver.switchTo().window(parentWindow);

        Thread.sleep(3000);
        driver.switchTo().defaultContent();

        driver.switchTo().frame(0);
        driver.switchTo().frame("CRMServer");
        driver.switchTo().frame("ScreensTOCFrm");
        driver.switchTo().frame("Functionmain");

        driver.findElement(By.id("spanFor4")).click();

        Thread.sleep(2000);
        driver.switchTo().frame("ifrmFor4");
        driver.findElement(By.xpath("//*[text()='New Entity']")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"subviewspanFor41\"]")).click();

        Thread.sleep(2000);
        driver.switchTo().defaultContent();

        driver.switchTo().frame(0);
        driver.switchTo().frame("CRMServer");

        driver.switchTo().frame("DataAreaFrm");
        driver.switchTo().frame("tempFrm");
        driver.switchTo().frame("tabContentFrm");
        driver.switchTo().frame("userArea");
        driver.switchTo().frame("IFrmtab0");
        driver.switchTo().frame("formDispFrame");

        Select gender=new Select(driver.findElement(By.xpath("//*[@id=\"det_tpageCont\"]/table/tbody/tr[5]/td[2]/select")));
        gender.selectByVisibleText("M");


    }
}

