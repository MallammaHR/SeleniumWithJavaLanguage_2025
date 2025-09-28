package com.myapp.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ChromeLaunchWithWDM 
{
	
    public static void main(String[] args)
    {
    	
        //open the browser
        WebDriver driver = new ChromeDriver();
        
        //URL
        driver.get("https://www.google.com");
        
         //print the Title
       String title= driver.getTitle();
   
       System.out.println("Title of the Web Page  is: " + title);
        
       
       //Validating whether the title of the web page is right or wrong --->Automation 
       if(title.equals("Google"))
       {
    	   System.out.println("Title of the web page is correct ....Pass ");
       }
       else
       {
    	   System.out.println("Title of the web page is not correct....Fail");
       }
       
       //close the driver
       driver.quit();
  
    }
}
