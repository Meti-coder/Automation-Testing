package com.modus.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class DemoLocators {
    public static void main(String[] args) {

        //launch(open) the chrome
        WebDriver driver=new ChromeDriver();

        //tells the browser to open this URL
        driver.get("https://www.saucedemo.com/");

        //Maximize the browser window
        driver.manage().window().maximize();

        //using name Locator
        driver.findElement(By.name("user-name")).sendKeys("standard_user");

        //using id Locator
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        //checking login button is displaying or not
        //boolean displayed = driver.findElement(By.id("login-button")).isDisplayed();
        //System.out.println(displayed);

        //click login button
        driver.findElement(By.id("login-button")).click();

        //using linkText Locator
//        driver.findElement(By.linkText("Sauce Labs Backpack")).click();
//        driver.findElement(By.partialLinkText("Sauce Labs Back")).click();

        //using className
//        List<WebElement> inventoryItems = driver.findElements(By.className("inventory_item"));
//        System.out.println("inventory_items :- "+inventoryItems.size());

        //tagName
//        List<WebElement> links=driver.findElements(By.tagName("img"));
//        System.out.println("Total number of links "+links.size());


        //cssSelectors

        //tag id
//        driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-backpack")).click();

        //Closing just one tab in my browser
//        driver.close();

        //Closing the entire browser with all tabs
//        driver.quit();
    }
}
