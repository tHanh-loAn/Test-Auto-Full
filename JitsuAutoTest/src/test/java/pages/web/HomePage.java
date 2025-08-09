package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.CommonWebController;

import java.time.Duration;

public class HomePage {
    private final String url = "https://openweathermap.org/";
    private final By searchInput = By.xpath("//div[@class='search-container']/input");
    private final By searchButton = By.xpath("//button[@type='submit' and @class='button-round dark']");
    private final By resultSearch = By.xpath("//ul[@class='search-dropdown-menu']//span[contains(text(),'Los Angeles, US')]");

    private final By cityNameLabel = By.xpath("//div[@class='current-container mobile-padding']//h2");
    private final By dateLabel = By.xpath("//div[@class='current-container mobile-padding']//h2/preceding-sibling::span");
    private final By temperatureLabel = By.xpath("//div[@class='current-container mobile-padding']//span[@class='heading']");

    public void openHomePage() {
        CommonWebController.initDriverTest(url);
    }

    public void searchCity(String city) {
        WebElement inputSearchBox = CommonWebController.getDriver().findElement(searchInput);
        CommonWebController.sendKeys(inputSearchBox, city);
        WebElement buttonSearch = CommonWebController.getDriver().findElement(searchButton);
        CommonWebController.click(buttonSearch);
        WebDriverWait wait = new WebDriverWait(CommonWebController.getDriver(), Duration.ofSeconds(5));
        WebElement resultSearchText = CommonWebController.getDriver().findElement(resultSearch);
        JavascriptException js = (JavascriptException) CommonWebController.getDriver();
//        js.executeScript("document.getElementByXpath('xpath_element').click();");

//        CommonWebController.click(resultSearchText);

    }

    public String getDisplayedCityName() {
        WebElement labelCityName = CommonWebController.getDriver().findElement(cityNameLabel);
        return CommonWebController.getText(labelCityName).trim();
    }

    public String getDisplayedDate() {
        WebElement labelDate = CommonWebController.getDriver().findElement(dateLabel);
        return CommonWebController.getText(labelDate).trim();
    }

    public String getDisplayedTemperature() {
        WebElement labelTemperature = CommonWebController.getDriver().findElement(temperatureLabel);
        return CommonWebController.getText(labelTemperature).trim();
    }
}
