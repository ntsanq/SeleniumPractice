package enrich_exercises.page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage extends BasePage {

    private final By maleGender = By.id("id_gender1");
    private final By femaleGender = By.id("id_gender2");
    private final By formLabel = By.xpath("//h2[contains(., 'Enter Account Information')]");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    // Personal info
    private final By passwordInput = By.id("password");
    private final By firstNameInput = By.name("first_name");
    private final By lastNameInput = By.name("last_name");
    private final By companyInput = By.name("company");

    // Addresses
    private final By address1Input = By.name("address1");
    private final By address2Input = By.name("address2");
    private final By countrySelect = By.id("country");
    private final By stateInput = By.name("state");
    private final By cityInput = By.name("city");
    private final By zipcodeInput = By.name("zipcode");
    private final By phoneNumberInput = By.name("mobile_number");

    // Date of birth
    private final By daySelect = By.id("days");
    private final By monthSelect = By.id("months");
    private final By yearSelect = By.id("years");

    // Checkboxes
    private final By newsletterCheckbox = By.id("newsletter");
    private final By offersCheckbox = By.id("optin");

    public SignUpPage(WebDriver driver) {
       super(driver);
    }

    public boolean isFormLabelDisplayed() {
        return isDisplayed(formLabel);
    }


    // --- Gender ---
    public void setTitle(String title) {
        if (title == null) return;
        if (title.equalsIgnoreCase("Mr")) click(maleGender);
        else if (title.equalsIgnoreCase("Mrs")) click(femaleGender);
    }

    // --- Basic info ---
    public void setPassword(String password) {
        type(passwordInput, password);
    }

    public void setFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void setLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void setCompany(String company) {
        type(companyInput, company);
    }

    // --- Address info ---
    public void setAddress1(String address) {
        type(address1Input, address);
    }

    public void setAddress2(String address) {
        type(address2Input, address);
    }

    public void setCountry(String country) {
        WebElement element = waitAndFind(countrySelect);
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

    // --- Date of birth ---
    public void setDateOfBirth(String day, String month, String year) {
        if (day != null && !day.isEmpty()) new Select(waitAndFind(daySelect)).selectByValue(day);
        if (month != null && !month.isEmpty()) new Select(waitAndFind(monthSelect)).selectByValue(month);
        if (year != null && !year.isEmpty()) new Select(waitAndFind(yearSelect)).selectByValue(year);
    }

    // --- Checkboxes ---
    public void setNewsletter(boolean subscribe) {
        WebElement checkbox = waitAndFind(newsletterCheckbox);
        if (checkbox.isSelected() != subscribe) checkbox.click();
    }

    public void setReceiveOffers(boolean receive) {
        WebElement checkbox = waitAndFind(offersCheckbox);
        if (checkbox.isSelected() != receive) checkbox.click();
    }

    // --- Actions ---
    public void clickSubmit() {
        click(createAccountButton);
    }




    // -==============- Main methods -=========-
    public void submitOnlyRequiredAccountInfo(String password, String firstName, String lastName, String address, String country, String city, String state, String zipcode, String phoneNumber) {
        setPassword(password);
        setFirstName(firstName);
        setLastName(lastName);
        setAddress1(address);
        setCountry(country);
        setState(state);
        setCity(city);
        setZipCode(zipcode);
        setPhoneNumber(phoneNumber);
        clickSubmit();
    }

    public void submitAllAccountInfo(
            String title,
            String password,
            String firstName,
            String lastName,
            String company,
            String address1,
            String address2,
            String country,
            String state,
            String city,
            String zipcode,
            String phoneNumber,
            String day,
            String month,
            String year,
            boolean subscribeNewsletter,
            boolean receiveOffers
    ) {
        // --- Title ---
        if (title != null) {
            if (title.equalsIgnoreCase("Mr")) {
                click(By.id("id_gender1"));
            } else if (title.equalsIgnoreCase("Mrs")) {
                click(By.id("id_gender2"));
            }
        }

        // --- Required fields ---
        if (password != null) setPassword(password);
        if (firstName != null) setFirstName(firstName);
        if (lastName != null) setLastName(lastName);
        if (address1 != null) setAddress1(address1);
        if (country != null) setCountry(country);
        if (state != null) setState(state);
        if (city != null) setCity(city);
        if (zipcode != null) setZipCode(zipcode);
        if (phoneNumber != null) setPhoneNumber(phoneNumber);

        // --- Optional fields ---
        if (company != null && !company.isEmpty()) {
            type(By.name("company"), company);
        }
        if (address2 != null && !address2.isEmpty()) {
            type(By.name("address2"), address2);
        }

        // --- Date of birth ---
        if (day != null && !day.isEmpty()) {
            new Select(waitAndFind(By.id("days"))).selectByValue(day);
        }
        if (month != null && !month.isEmpty()) {
            new Select(waitAndFind(By.id("months"))).selectByValue(month);
        }
        if (year != null && !year.isEmpty()) {
            new Select(waitAndFind(By.id("years"))).selectByValue(year);
        }

        // --- Checkboxes ---
        WebElement newsletter = waitAndFind(newsletterCheckbox);
        WebElement offers = waitAndFind(offersCheckbox);
        if (subscribeNewsletter && !newsletter.isSelected()) newsletter.click();
        if (receiveOffers && !offers.isSelected()) offers.click();

        clickSubmit();
    }

}
