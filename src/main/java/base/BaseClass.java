package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class BaseClass {

    public WebDriver driver;

    public void initializeBrowser() {

    	String browser =
    	        System.getProperty("browser");

    	if(browser == null) {

    	    browser =
    	            Thread.currentThread()
    	                  .getName()
    	                  .contains("Edge")
    	            ? "edge"
    	            : "chrome";
    	}

        DriverFactory.initDriver(browser);

        driver = DriverFactory.getDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get(
                "https://tutorialsninja.com/demo/");
    }

    public void closeBrowser() {

        DriverFactory.quitDriver();
    }
}