
import framework.UIActions
import framework.ReportMetadata
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebElement

ReportMetadata.set(
    module: "checkout flow",
    feature: "credit order",
    story: "credit order",
    priority: "high",
    severity: "high"
)

// ======================================================
// 1. OPEN BROWSER
// ======================================================

UIActions.comment("STEP 1: Open browser")

UIActions.openBrowser(
    'https://staging.zumrafood.com/en/',
    'Open ZumraFood Website'
)

def driver = DriverFactory.getWebDriver()
assert driver != null : "WebDriver is null!"

println("Current URL: " + driver.getCurrentUrl())

UIActions.delay(5)

// ======================================================
// 2. LOGIN
// ======================================================

// Login Button
TestObject loginBtn = findTestObject(
    'Object Repository/Cart count/Page_Zumra - The Republic of Asian Ingredients/span_Login'
)

UIActions.waitForElementClickable(loginBtn, 20, "Wait For Login Button")
UIActions.click(loginBtn, "Click Login Button")

// Phone
TestObject phoneField = findTestObject(
    'Object Repository/Cart count/Page_Login  Zumra - The Republic of Asian Ingredients/input__input-1819'
)

UIActions.waitForElementVisible(phoneField, 20, "Wait For Phone Field")

String phone = "01800747474"
UIActions.setText(phoneField, phone, "Enter Fixed Phone Number")

// Continue
TestObject continueBtn = findTestObject(
    'Object Repository/Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/span_Continue'
)

UIActions.waitForElementClickable(continueBtn, 20, "Wait For Continue Button")
UIActions.click(continueBtn, "Click Continue")

// OTP Fields
TestObject otp1 = new TestObject('otp1')
otp1.addProperty("xpath", ConditionType.EQUALS,
    "(//input[contains(@class,'otp-input')])[1]")

TestObject otp2 = new TestObject('otp2')
otp2.addProperty("xpath", ConditionType.EQUALS,
    "(//input[contains(@class,'otp-input')])[2]")

TestObject otp3 = new TestObject('otp3')
otp3.addProperty("xpath", ConditionType.EQUALS,
    "(//input[contains(@class,'otp-input')])[3]")

TestObject otp4 = new TestObject('otp4')
otp4.addProperty("xpath", ConditionType.EQUALS,
    "(//input[contains(@class,'otp-input')])[4]")

UIActions.waitForElementVisible(otp1, 20, "Wait For OTP Fields")

// Enter Fixed OTP
String otp = "8709"
char[] d = otp.toCharArray()

UIActions.setText(otp1, d[0].toString(), "Enter OTP Digit 1")
UIActions.setText(otp2, d[1].toString(), "Enter OTP Digit 2")
UIActions.setText(otp3, d[2].toString(), "Enter OTP Digit 3")
UIActions.setText(otp4, d[3].toString(), "Enter OTP Digit 4")

// Submit OTP
TestObject submitBtn = findTestObject(
    'Object Repository/Cart count/Page_1 new message/span_Continue'
)

UIActions.waitForElementClickable(submitBtn, 20, "Wait For Submit Button")
UIActions.click(submitBtn, "Submit OTP")
UIActions.waitForPageLoad(20, "Wait For Home Page")

UIActions.comment("Login Completed")

// ======================================================
// 3. ADD PRODUCTS
// ======================================================

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    1
)

UIActions.comment("START ORDER FLOW")

// ======================================================
// 4. OPEN CART → CHECKOUT
// ======================================================

UIActions.click(
    findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img')
)

// First Proceed to Checkout
TestObject proceedBtn = findTestObject(
    'cancel order/Page_1 new message/button_Proceed To Checkout'
)

UIActions.waitForElementPresent(proceedBtn, 10)

WebElement proceedElement = UIActions.findWebElement(proceedBtn, 10)

UIActions.executeJavaScript(
    "arguments[0].scrollIntoView({block: 'center'});",
    [proceedElement]
)

UIActions.delay(2)

UIActions.executeJavaScript(
    "arguments[0].click();",
    [proceedElement]
)

// Verify Checkout Opened
TestObject todayDelivery = new TestObject()
todayDelivery.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
)

assert UIActions.verifyElementPresent(todayDelivery, 10) :
    "Checkout page did not open"

UIActions.comment("Checkout page opened successfully")

// ======================================================
// 5. DELIVERY SELECTION
// ======================================================

UIActions.scrollToElement(
    findTestObject('cancel order/Page_1 new message/div_Today Delivery'),
    10
)

boolean isTodaySelected = false

TestObject today = new TestObject()
today.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
)

boolean todayAvailable =
    UIActions.verifyElementPresent(today, 3) &&
    UIActions.verifyElementClickable(today)

if (todayAvailable) {

    UIActions.comment("Today Delivery selected")
    UIActions.click(today)
    isTodaySelected = true

} else {

    UIActions.comment("Today disabled → Schedule Delivery")

    TestObject schedule = new TestObject()
    schedule.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "//div[@role='option' and .//div[contains(text(),'Schedule Delivery')]]"
    )

    UIActions.click(schedule)

    // Select first available date
    TestObject dateObj = new TestObject()
    dateObj.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "(//div[contains(@class,'v-date-picker-month__day')]/button[not(@disabled) and not(contains(@class,'v-btn--disabled'))])[1]"
    )

    WebElement firstAvailableDate = UIActions.findWebElement(dateObj, 10)

    assert firstAvailableDate != null :
        "No available scheduled delivery date found"

    String selectedDate = firstAvailableDate.getAttribute("aria-label")

    UIActions.comment("Selecting first available date: " + selectedDate)

    firstAvailableDate.click()
    UIActions.delay(2)

    UIActions.comment("Scheduled delivery date selected")
}

// Second Proceed to Checkout
if (isTodaySelected) {
    UIActions.comment("Today Delivery → Proceed to Payment")
} else {
    UIActions.comment("Schedule Delivery → Date only → Proceed to Payment")
}

UIActions.click(
    findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout')
)

// ======================================================
// 6. WALLET
// ======================================================

UIActions.delay(3)

TestObject walletToggle = new TestObject('walletToggle')
walletToggle.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'v-switch')]//input[@type='checkbox']"
)

if (UIActions.verifyElementPresent(walletToggle, 5)) {

    WebElement walletElement = UIActions.findWebElement(walletToggle, 5)

    if (walletElement.isSelected()) {

        UIActions.comment("Wallet is enabled → disabling it")

        TestObject walletClick = new TestObject('walletClick')
        walletClick.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//div[contains(@class,'v-switch')]//div[contains(@class,'v-selection-control__input')]"
        )

        UIActions.click(walletClick)
        UIActions.delay(1)

        WebElement updatedWallet = UIActions.findWebElement(walletToggle, 5)

        UIActions.verifyEqual(updatedWallet.isSelected(), false)

    } else {

        UIActions.comment("Wallet already disabled")
    }

} else {

    UIActions.comment("Wallet toggle not found on checkout page")
}

// ======================================================
// 7. CREDIT CARD PAYMENT
// ======================================================

TestObject creditCard = new TestObject()
creditCard.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//h3[normalize-space()='Credit Card']"
)

UIActions.waitForElementClickable(creditCard, 20)
UIActions.click(creditCard)
UIActions.click(creditCard)

TestObject payNowBtn = new TestObject()
payNowBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[.//span[normalize-space()='Pay Now']]"
)

UIActions.waitForElementVisible(payNowBtn, 10)
UIActions.waitForElementClickable(payNowBtn, 20)
UIActions.verifyElementPresent(payNowBtn, 10)
UIActions.click(payNowBtn)


UIActions.comment("Pay Now clicked successfully")

// Card Number
TestObject number = new TestObject()
number.addProperty("id", ConditionType.EQUALS, "number")

UIActions.waitForElementVisible(number, 10)
UIActions.setText(number, "5160 4600 1762 6012")

// Expiry
TestObject expiry = new TestObject()
expiry.addProperty("id", ConditionType.EQUALS, "expiry")

UIActions.waitForElementVisible(expiry, 10)
UIActions.setText(expiry, "12/30")

// CVC
TestObject cvc = new TestObject()
cvc.addProperty("id", ConditionType.EQUALS, "cvc")

UIActions.waitForElementVisible(cvc, 10)
UIActions.setText(cvc, "444")

// Name
TestObject name = new TestObject()
name.addProperty("id", ConditionType.EQUALS, "name")

UIActions.waitForElementVisible(name, 10)
UIActions.setText(name, "testing team")

UIActions.comment("Payment details entered successfully")

// Pay / Confirm
TestObject payBtn = new TestObject()
payBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[contains(.,'Pay') or contains(.,'Confirm')]"
)

UIActions.click(payBtn)
UIActions.delay(30)

// ======================================================
// 8. PAYMOB ACS
// ======================================================

TestObject iframe = new TestObject()
iframe.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//iframe[contains(@src,'paymobsolutions.com')]"
)

UIActions.waitForElementPresent(iframe, 30)
UIActions.waitForElementVisible(iframe, 30)

int attempts = 0
boolean switched = false

while (attempts < 3 && !switched) {

    try {

        UIActions.switchToFrame(iframe, 10)
        switched = true

    } catch (Exception e) {

        UIActions.delay(2)
        attempts++
    }
}

assert switched : "Could not switch to Paymob iframe"

UIActions.comment("Switched to iframe")
UIActions.delay(3)

// Submit inside iframe
TestObject acsSubmitBtn = new TestObject()
acsSubmitBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[@type='submit' or contains(.,'Submit')] | //input[@type='submit']"
)

UIActions.waitForElementVisible(acsSubmitBtn, 30)
UIActions.waitForElementClickable(acsSubmitBtn, 30)
UIActions.click(acsSubmitBtn)

UIActions.comment("Payment submitted")

// ======================================================
// 9. VERIFY SUCCESS
// ======================================================

TestObject success = new TestObject()
success.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(.,'success') or contains(.,'confirmed') or contains(.,'received')]"
)

UIActions.waitForElementPresent(success, 30)

UIActions.comment("ORDER COMPLETED SUCCESSFULLY")

// Leave browser open for ReportListener screenshot.
