package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage extends BasePage {

    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    private final By passwordInput = By.id("password");
    private final By firstNameInput = By.name("first_name");
    private final By lastNameInput = By.name("last_name");
    private final By address1Input = By.name("address1");
    private final By countryInput = By.id("country");
    private final By stateInput = By.name("state");
    private final By cityInput = By.name("city");
    private final By zipcodeInput = By.name("zipcode");
    private final By phoneNumberInput = By.name("mobile_number");


    public SignUpPage(WebDriver driver) {
       super(driver);
    }

    public void setPassword(String password) {
        type(passwordInput, password);
    }

    public void setFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void setLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void setAddress(String address) {
        type(address1Input, address);
    }

    public void setCountry(String country) {
        WebElement element = waitAndFind(countryInput);
        Select select = new Select(element);
        select.selectByVisibleText(country);
    }

    public void setState(String state) {
        type(stateInput, state);
    }

    public void setCity(String city) {
        type(cityInput, city);
    }

    public void setZipCode(String zipCode) {
        type(zipcodeInput, zipCode);
    }

    public void setPhoneNumber(String phoneNumber) {
        type(phoneNumberInput, phoneNumber);
    }

    public void clickSubmit() {
        click(createAccountButton);
    }


    public void submitOnlyRequiredAccountInfo(String password, String firstName, String lastName, String address, String country, String city, String state, String zipcode, String phoneNumber) {
        setPassword(password);
        setFirstName(firstName);
        setLastName(lastName);
        setAddress(address);
        setCountry(country);
        setState(state);
        setCity(city);
        setZipCode(zipcode);
        setPhoneNumber(phoneNumber);
        clickSubmit();
    }
}
