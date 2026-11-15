import framework.UIActions
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling

import org.openqa.selenium.WebElement

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "checkout flow",
	
		feature: "credit order  ",
	
		story: "credit order",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)

// ======================================================
// 1. OPEN APP + LOGIN
// ======================================================
UIActions.openBrowser('')
UIActions.navigateToUrl('https://zufrontend-staging.o2.zumrahub.com/')

CustomKeywords.'auth.Login.loginWithOTP'('01800000454')

// ======================================================
// 2. ADD PRODUCTS
// ======================================================
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    1
)

UIActions.comment("🛒 START ORDER FLOW")

// ======================================================
// 3. OPEN CART → CHECKOUT
// ======================================================
UIActions.click(findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'))

TestObject checkoutBtn = findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout')

UIActions.hideIframes()
UIActions.waitForElementClickable(checkoutBtn, 20)
UIActions.click(checkoutBtn)

// ======================================================
// DELIVERY
// ======================================================
boolean isToday = false

TestObject today = new TestObject()
today.addProperty("xpath", ConditionType.EQUALS,
"//div[@role='option' and contains(.,'Today Delivery')]")

if (UIActions.verifyElementPresent(today, 3) &&
    UIActions.verifyElementClickable(today)) {

    UIActions.click(today)
    isToday = true
    UIActions.comment("✅ Today Delivery selected")

} else {

    UIActions.comment("⚠️ Today not available → Schedule Delivery")

    TestObject schedule = new TestObject()
    schedule.addProperty("xpath", ConditionType.EQUALS,
    "//div[@role='option' and contains(.,'Schedule')]")

    UIActions.click(schedule)

    TestObject date = new TestObject()
    date.addProperty("xpath", ConditionType.EQUALS,
    "//div[contains(@class,'v-date-picker-table')]//button[not(@disabled)]")

    List<WebElement> dates = UIActions.findWebElements(date, 10)
    if (!dates.isEmpty())
        dates.get(0).click()

    TestObject slot = new TestObject()
    slot.addProperty("xpath", ConditionType.EQUALS,
    "//div[@role='option' and not(contains(@class,'disabled'))]")

    List<WebElement> slots = UIActions.findWebElements(slot, 10)
    if (!slots.isEmpty())
        slots.get(0).click()

    TestObject continueBtn = new TestObject()
    continueBtn.addProperty("xpath", ConditionType.EQUALS,
    "//button[.//span[normalize-space()='Continue']]")

    UIActions.click(continueBtn)
}

if (isToday)
    UIActions.comment("➡️ Today Flow → SKIP Continue → Direct Checkout")
else
    UIActions.comment("➡️ Schedule Flow → Continue already clicked")

// ======================================================
// PLACE ORDER
// ======================================================
UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))
UIActions.delay(3)

// ======================================================
// WALLET
// ======================================================
TestObject walletToggle = new TestObject()
walletToggle.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//input[@role='switch' and @type='checkbox']"
)

if (UIActions.verifyElementPresent(walletToggle, 5)) {

    String checked = UIActions.getAttribute(walletToggle, "aria-checked")

    if ("true".equals(checked)) {

        UIActions.comment("Wallet is ON - Turning it OFF")
        UIActions.click(walletToggle)
        UIActions.delay(1)

    } else {

        UIActions.comment("Wallet already OFF")

    }
}

// ======================================================
// CREDIT CARD
// ======================================================
TestObject creditCard = new TestObject()
creditCard.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//h3[normalize-space()='Credit Card']"
)

UIActions.waitForElementClickable(creditCard,20)
UIActions.click(creditCard)
UIActions.click(creditCard)

// ======================================================
// PAY NOW
// ======================================================
TestObject payNowBtn = new TestObject()
payNowBtn.addProperty("xpath", ConditionType.EQUALS,
"//button[.//span[normalize-space()='Pay Now']]")

UIActions.waitForElementVisible(payNowBtn,10)
UIActions.waitForElementClickable(payNowBtn,20)
UIActions.verifyElementPresent(payNowBtn,10)
UIActions.click(payNowBtn)

UIActions.comment("💳 Pay Now clicked successfully")

// ======================================================
// CARD DETAILS
// ======================================================
TestObject number = new TestObject()
number.addProperty("id", ConditionType.EQUALS, "number")

UIActions.waitForElementVisible(number,10)
UIActions.setText(number,"4242424242424242")

TestObject expiry = new TestObject()
expiry.addProperty("id", ConditionType.EQUALS,"expiry")

UIActions.waitForElementVisible(expiry,10)
UIActions.setText(expiry,"12/30")

TestObject cvc = new TestObject()
cvc.addProperty("id", ConditionType.EQUALS,"cvc")

UIActions.waitForElementVisible(cvc,10)
UIActions.setText(cvc,"123")

TestObject name = new TestObject()
name.addProperty("id", ConditionType.EQUALS,"name")

UIActions.waitForElementVisible(name,10)
UIActions.setText(name,"testing team")

UIActions.comment("💳 Payment details entered successfully")

// ======================================================
// SUBMIT PAYMENT
// ======================================================
TestObject payBtn = new TestObject()
payBtn.addProperty("xpath", ConditionType.EQUALS,
"//button[contains(.,'Pay') or contains(.,'Confirm')]")

UIActions.click(payBtn)

// ======================================================
// PAYMOB ACS
// ======================================================
TestObject iframe = new TestObject()
iframe.addProperty("xpath", ConditionType.EQUALS,
"//iframe[contains(@src,'paymobsolutions.com')]")

UIActions.waitForElementPresent(iframe,30)
UIActions.waitForElementVisible(iframe,30)

int attempts = 0
boolean switched = false

while (attempts < 3 && !switched) {
    try {
        UIActions.switchToFrame(iframe,10)
        switched = true
    } catch (Exception e) {
        UIActions.delay(2)
        attempts++
    }
}

assert switched

UIActions.comment("✅ Switched to iframe")
UIActions.delay(3)

TestObject submitBtn = new TestObject()
submitBtn.addProperty("xpath", ConditionType.EQUALS,
"//button[@type='submit' or contains(.,'Submit')] | //input[@type='submit']")

UIActions.waitForElementVisible(submitBtn,30)
UIActions.waitForElementClickable(submitBtn,30)
UIActions.click(submitBtn)

UIActions.comment("✅ Payment submitted")

// ======================================================
// VERIFY SUCCESS
// ======================================================
TestObject success = new TestObject()
success.addProperty("xpath", ConditionType.EQUALS,
"//div[contains(.,'success') or contains(.,'confirmed') or contains(.,'received')]")

UIActions.waitForElementPresent(success,30)

UIActions.comment("🎉 ORDER COMPLETED SUCCESSFULLY")

UIActions.closeBrowser()