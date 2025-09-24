package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import constants.Constants;
import java.time.Duration;

public class SearchResultsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//div[contains(@class,'css-1dbjc4n r-1awozwy r-1xfd6ze r-1loqt21 r-18u37iz r-1777fci r-1w50u8q r-ah5dr5 r-1otgn73')]")
    private WebElement searchResultsContainer;

    @FindBy(xpath = "//div[contains(text(),'Select your departure')]")
    private WebElement departureHeader;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        ConfigReader config = new ConfigReader();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(
                Integer.parseInt(config.getProperty("explicit.wait"))
        ));
        PageFactory.initElements(driver, this);
    }

    public boolean isSearchResultsPageDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains(Constants.SEARCH_URL_PATTERN));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}