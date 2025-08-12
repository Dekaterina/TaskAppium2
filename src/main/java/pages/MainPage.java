package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class MainPage {

    protected final AndroidDriver driver;

    @AndroidFindBy(id="editText")
    private WebElement editText;

    @AndroidFindBy(id="submitButton")
    private WebElement submitButton;

    @AndroidFindBy(id="resultText")
    private WebElement resultText;

    @AndroidFindBy(id="openNewActivityButton")
    private WebElement openNewActivityButton;

    @AndroidFindBy(id="newActivityTitle")
    private WebElement newActivityTitle;

    public MainPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void enterText(String text) {
        editText.clear();
        editText.sendKeys(text);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public String getResultText() {
        return resultText.getText();
    }

    public void clickOpenNewActivityButton() {
        openNewActivityButton.click();
    }

    public boolean isNewActivityDisplayed() {
        try {
            return newActivityTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}