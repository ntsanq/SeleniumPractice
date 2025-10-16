package enrich_exercises.page_objects;

import enrich_exercises.models.PaymentData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class PaymentPage extends BasePage {

    public static final String TITLE = "Automation Exercise - Payment";

    private final By paymentHeading = By.xpath("h2[contains(text(), 'Payment')]");
    private final By nameOnCardInput = By.name("name_on_card");
    private final By cardNumberInput = By.name("card_number");
    private final By cvcInput = By.xpath("//input[@data-qa='cvc' and @name='cvc']");
    private final By expiryMonthInput = By.name("expiry_month");
    private final By expiryYearInput = By.name("expiry_year");
    private final By submitButton = By.id("submit");
    private final By successMessage =By.xpath("//div[@id='success_message']//div[contains(@class, 'alert')]");


    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPaymentHeadingDisplayed() { // Todo: create a util/generic function to check, maybe store somewhere else
        return isDisplayed(paymentHeading);
    }

    public void fillPaymentInformation(PaymentData data) {
        type(nameOnCardInput, data.nameOnCard);
        type(cardNumberInput, data.cardNumber);
        type(nameOnCardInput, data.nameOnCard);
        type(cvcInput, data.cvc);
        type(expiryMonthInput, data.expirationMonth);
        type(expiryYearInput, data.expirationYear);
    }

    public void submitPaymentInformation() {
        click(submitButton);
    }

    public String getSuccessMessageText() {
        return waitUntilVisible(successMessage).getText().trim();
    }

}
