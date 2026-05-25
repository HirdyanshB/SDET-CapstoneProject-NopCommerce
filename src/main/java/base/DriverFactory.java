package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static ThreadLocal<WebDriver> tlDriver =
            new ThreadLocal<>();

    public static void initDriver(String browser) {

        boolean headless =
                Boolean.parseBoolean(
                        System.getProperty(
                                "headless",
                                "false"));

        if(browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();

            ChromeOptions options =
                    new ChromeOptions();

            if(headless) {

                options.addArguments("--headless=new");

                options.addArguments("--window-size=1920,1080");
            }

            tlDriver.set(
                    new ChromeDriver(options));
        }

        else if(browser.equalsIgnoreCase("edge")) {

            WebDriverManager.edgedriver().setup();

            EdgeOptions options =
                    new EdgeOptions();

            if(headless) {

                options.addArguments("--headless=new");

                options.addArguments("--window-size=1920,1080");
            }

            tlDriver.set(
                    new EdgeDriver(options));
        }
    }

    public static synchronized WebDriver getDriver() {

        return tlDriver.get();
    }

    public static void quitDriver() {

        tlDriver.get().quit();

        tlDriver.remove();
    }
}