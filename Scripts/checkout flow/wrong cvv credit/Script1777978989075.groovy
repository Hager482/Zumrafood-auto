import framework.UIActions
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebDriver
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import java.io.File

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "checkout flow",
	
		feature: "wrong cvv ",
	
		story: "wrong cvv",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)
UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// Load cookies...

UIActions.loadCookies(
	"cookies.data",
	"Load Login Cookies"
)

println("Cookies loaded successfully")

// ===== REFRESH =====
UIActions.refresh(
	"Refresh After Loading Cookies"
)

// ===== WAIT FOR PAGE =====
UIActions.waitForPageLoad(
	20,
	"Wait For Page Load"
)

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    1
)

UIActions.comment("🛒 START ORDER FLOW")

UIActions.click(findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'))

TestObject checkoutBtn = findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout')

UIActions.executeJavaScript("""
    document.querySelectorAll('iframe').forEach(function(f){
        f.style.display='none';
        f.style.pointerEvents='none';
        f.style.visibility='hidden';
    });
""", null)

UIActions.waitForElementClickable(checkoutBtn, 20)
UIActions.click(checkoutBtn)

boolean isToday = false

TestObject todayBtn = new TestObject()
todayBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[@role='option'][contains(.,'Today Delivery')]"
)

if (UIActions.verifyElementPresent(todayBtn, 5) &&
    UIActions.verifyElementClickable(todayBtn)) {

    try {
        UIActions.waitForElementClickable(todayBtn, 5)
        UIActions.click(todayBtn)

        isToday = true
        UIActions.comment("✅ Today Delivery selected")

    } catch (Exception e) {
        UIActions.comment("⚠️ Today exists but not clickable")
    }
}

if (!isToday) {

    UIActions.comment("⚠️ Today unavailable → selecting Schedule")

    TestObject schedule = new TestObject()
    schedule.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "//div[@role='option'][contains(.,'Schedule')]"
    )

    UIActions.waitForElementClickable(schedule, 10)
    UIActions.click(schedule)

    TestObject date = new TestObject()
    date.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "(//div[contains(@class,'v-date-picker-table')]//button[not(@disabled)])[1]"
    )

    UIActions.waitForElementClickable(date, 10)
    UIActions.click(date)

    TestObject slot = new TestObject()
    slot.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "(//div[@role='option' and not(contains(@class,'disabled'))])[1]"
    )

    UIActions.waitForElementClickable(slot, 10)
    UIActions.click(slot)

    TestObject continueBtn = new TestObject()
    continueBtn.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "//button[.//span[normalize-space()='Continue']]"
    )

    UIActions.waitForElementClickable(continueBtn, 10)
    UIActions.click(continueBtn)

    UIActions.comment("✅ Schedule Delivery selected")
}

UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))

UIActions.delay(3)

TestObject walletToggle = new TestObject()
walletToggle.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//input[@role='switch']"
)

if (UIActions.verifyElementPresent(walletToggle, 5)) {

    String isChecked = UIActions.getAttribute(walletToggle, "aria-checked")

    if (isChecked == "true") {

        UIActions.comment("⚠️ Wallet is enabled → disabling it")

        UIActions.click(walletToggle)

        UIActions.delay(1)

        UIActions.verifyEqual(
            UIActions.getAttribute(walletToggle, "aria-checked"),
            "false"
        )

    } else {

        UIActions.comment("✅ Wallet already disabled")
    }

} else {

    UIActions.comment("ℹ️ Wallet toggle not found on checkout page")
}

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

UIActions.comment("💳 Pay Now clicked successfully")

TestObject number = new TestObject()
number.addProperty("id", ConditionType.EQUALS, "number")

UIActions.waitForElementVisible(number, 10)
UIActions.setText(number, "5160 4600 1762 6012")

TestObject expiry = new TestObject()
expiry.addProperty("id", ConditionType.EQUALS, "expiry")

UIActions.waitForElementVisible(expiry, 10)
UIActions.setText(expiry, "12/30")

TestObject cvc = new TestObject()
cvc.addProperty("id", ConditionType.EQUALS, "cvc")

UIActions.waitForElementVisible(cvc, 10)
UIActions.setText(cvc, "444")

TestObject name = new TestObject()
name.addProperty("id", ConditionType.EQUALS, "name")

UIActions.waitForElementVisible(name, 10)
UIActions.setText(name, "testing team")

UIActions.comment("💳 Payment details entered successfully")

TestObject payBtn = new TestObject()
payBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[contains(.,'Pay') or contains(.,'Confirm')]"
)

UIActions.click(payBtn)

UIActions.delay(30)

String currentUrl = UIActions.getUrl()

UIActions.verifyNotMatch(
    currentUrl,
    ".*thank.*you.*",
    true
)

UIActions.comment("✅ User NOT redirected to Thank You page")

TestObject decline = new TestObject()
decline.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//*[contains(text(),'declined') or contains(text(),'failed') or contains(text(),'Declined')]"
)

UIActions.waitForElementVisible(decline, 20)

UIActions.comment("✅ Payment declined message displayed")

UIActions.closeBrowser()