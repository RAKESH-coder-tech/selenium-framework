package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import constants.Constants;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private ConfigReader config;
    


    // Locators
    @FindBy(xpath = "//div[@data-testid='to-testID-origin']//input")
    private WebElement fromCityField;

    @FindBy(xpath = "//div[@data-testid='to-testID-destination']//input")
    private WebElement toCityField;

    @FindBy(xpath = "//div[@data-testid='home-page-travellers']//div[contains(@class,'css-1dbjc4n r-1awozwy r-18u37iz r-1wtj0ep')]")
    private WebElement passengerDropdown;

    @FindBy(xpath = "//div[@data-testid='Adult-testID-plus-one-cta']")
    private WebElement adultPlusButton;

    @FindBy(xpath = "//div[@data-testid='home-page-travellers-done-cta']")
    private WebElement passengerDoneButton;

    @FindBy(xpath = "//div[@data-testid='home-page-flight-cta']")
    private WebElement searchFlightButton;

    @FindBy(xpath = "//div[text()='one way']")
    private WebElement oneWayRadio;

    @FindBy(xpath = "//div[text()='round trip']")
    private WebElement roundTripRadio;

    @FindBy(xpath = "//div[@data-testid='return-date-dropdown-label-test-id']")
    private WebElement returnDateField;

    @FindBy(xpath = "//div[text()='Currency']")
    private WebElement currencyDropdown;

    @FindBy(xpath = "//div[contains(@class,'css-76zvg2 r-cqee49 r-1enofrn r-1ozqkpa')]")
    private List<WebElement> specialCategoryRadioButtons;

    @FindBy(xpath = "//div[text()='Special Assistance']")
    private WebElement specialAssistanceRadioButtons;

    //div[contains(@class,'css-1dbjc4n r-1awozwy r-1loqt21 r-18u37iz r-15d164r r-1p4rafz r-1otgn73')]//div[contains(@class,'css-1dbjc4n r-1awozwy r-1loqt21 r-18u37iz r-15d164r r-1p4rafz r-1otgn73')]

    @FindBy(xpath = "//div[text()='Family & Friends']")
    private WebElement familyFriendsRadio;

    @FindBy(xpath = "//div[text()='Family & Friends']/parent::div")
    private WebElement familyFriendsContainer;

    @FindBy(xpath = "//div[@data-testid='home-page-flight-cta']")
    private WebElement flightTab;

    // XPath constants
    private static final String FAMILY_FRIENDS_PARENT_XPATH = "//div[text()='Family & Friends']/parent::div[contains(@class,'r-1loqt21')]";
    private static final String FAMILY_FRIENDS_ANCESTOR_XPATH = "//div[text()='Family & Friends']/ancestor::div[contains(@class,'r-1loqt21')]";
    private static final String FAMILY_FRIENDS_XPATH = "//div[text()='Family & Friends']";

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.config = new ConfigReader();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(
                Integer.parseInt(config.getProperty("explicit.wait"))
        ));
        PageFactory.initElements(driver, this);
    }

    public void navigateToHomePage() {
        driver.get(config.getProperty("url"));
//        wait.until(ExpectedConditions.visibilityOf(flightTab));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        ExpectedCondition<Boolean> pageLoadCondition = wd ->
                ((JavascriptExecutor) wd).executeScript("return document.readyState")
                        .equals("complete");
        wait.until(pageLoadCondition);


    }

    public void selectFromCity(String city) {
        wait.until(ExpectedConditions.elementToBeClickable(fromCityField)).click();
        WebElement cityOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + city + "']")
        ));
        cityOption.click();
    }

    public void selectToCity(String partialCode, String fullCityName) {
        wait.until(ExpectedConditions.elementToBeClickable(toCityField)).click();
        toCityField.sendKeys(partialCode);

        // Wait for dropdown to appear
        try {
            Thread.sleep(1000); // Small wait for dropdown to populate
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        WebElement cityOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'" + fullCityName + "')]")
        ));
        cityOption.click();
    }

    public int getSpecialCategoryRadioButtonCount() {
        int countOfRadioButtons=specialCategoryRadioButtons.size();
        if(specialAssistanceRadioButtons.isDisplayed()) countOfRadioButtons +=1;
        return countOfRadioButtons;
    }

    public boolean validateRadioButtonPresence(String buttonText) {
        try {
            if(buttonText.contains("Govt")){
                WebElement radioButton = driver.findElement(
                        By.xpath("(//div[text()='" + buttonText + "'])[2]")
                );
                return radioButton.isDisplayed();
            }
        else{
            WebElement radioButton = driver.findElement(
                    By.xpath("//div[text()='" + buttonText + "']")
            );

            return radioButton.isDisplayed();}
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isFamilyFriendsSelected() {
        try {
            WebElement selectedElement = driver.findElement(By.xpath(FAMILY_FRIENDS_PARENT_XPATH));
            return selectedElement != null;
        } catch (NoSuchElementException e) {
            try {
                WebElement anySelected = driver.findElement(By.xpath(FAMILY_FRIENDS_ANCESTOR_XPATH));
                return anySelected != null;
            } catch (NoSuchElementException ex) {
                return false;
            }
        }
    }

    public void selectFamilyFriends() throws InterruptedException {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath(FAMILY_FRIENDS_XPATH)
        ));
        element.click();
        Thread.sleep(1000);
    }

    public boolean isFamilyFriendsElementPresent() {
        try {
            WebElement element = driver.findElement(By.xpath(FAMILY_FRIENDS_XPATH));
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void selectOneWayTrip() {
        wait.until(ExpectedConditions.elementToBeClickable(oneWayRadio)).click();
    }

    public boolean isReturnDateDisabled() {
        String ariaDisabled = returnDateField.getAttribute(Constants.ARIA_DISABLED);
        String style = returnDateField.getAttribute(Constants.STYLE);

        return "true".equals(ariaDisabled) ||
                (style != null && style.contains("background-color: rgb(238, 238, 238);"));
    }

    public void openPassengerDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(passengerDropdown)).click();
    }

    public void selectAdultPassengers(int count) {
        int currentCount = Constants.DEFAULT_ADULT_COUNT;
        while (currentCount < count) {
            wait.until(ExpectedConditions.elementToBeClickable(adultPlusButton)).click();
            currentCount++;
        }
        wait.until(ExpectedConditions.elementToBeClickable(passengerDoneButton)).click();
    }

    public String getPassengerCount() {
        return passengerDropdown.getText();
    }

    public void selectCurrency(String currency) {
        wait.until(ExpectedConditions.elementToBeClickable(currencyDropdown)).click();
        WebElement currencyOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + currency + "']")
        ));
        currencyOption.click();
    }

    public void clickSearchFlights() {
        wait.until(ExpectedConditions.elementToBeClickable(searchFlightButton)).click();
    }
}