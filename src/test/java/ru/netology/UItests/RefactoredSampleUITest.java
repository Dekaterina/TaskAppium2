package ru.netology.UItests;

import io.appium.java_client.android.AndroidDriver;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.DesiredCapabilities;
import ru.netology.pages.MainPage;

import java.net.MalformedURLException;
import java.net.URL;

public class RefactoredSampleUITest {

    private AndroidDriver driver;
    private MainPage page;

    @Before
    public void setup() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("appPackage", "com.example.myapplication");
        caps.setCapability("appActivity", ".MainActivity");
        caps.setCapability("automationName", "UiAutomator2");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
        page = new MainPage(driver);
    }

    @Test
    public void testInputAndSubmit() {
        page.enterText("Hello World");
        page.clickSubmit();
        assert page.getResultText().equals("Submitted: Hello World");
    }

    @Test
    public void testEmptyStringSubmission() {
        page.enterText(""); // Ввод пустой строку
        page.clickSubmit();
        assert page.getResultText().isEmpty();
    }

    @Test
    public void testOpenNewActivity() {
        page.clickOpenNewActivityButton(); // Переход в новую активность
        assert page.isNewActivityDisplayed();
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}