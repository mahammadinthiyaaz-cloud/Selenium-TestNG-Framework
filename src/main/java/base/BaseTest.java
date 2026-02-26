package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ConfigReader;

public class BaseTest {

    protected WebDriver driver;
    ConfigReader config;

    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional String browser) {

        config = new ConfigReader();

        if (browser == null) {
            browser = config.getBrowser();
        }

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.get(config.getUrl());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}

