package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {
    public static void main(String[] args) {

        //1)Launch browser (chrome)
        WebDriver webDriver=new ChromeDriver();

        //2)Open URL https://chrome.com/
        webDriver.get("https://chrome.com/");

        //3)get page Title
        String title = webDriver.getTitle();

        if(title.equals("Google Chrome – The Fast and Secure Web Browser Built to be Yours")){
            System.out.println("TestCase Passed");
        }else{
            System.out.println("TestCase Failed");
        }

        //4)Close Chrome
        //webDriver.close();
        webDriver.quit();
    }
}
