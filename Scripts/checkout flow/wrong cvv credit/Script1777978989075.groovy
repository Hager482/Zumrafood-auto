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
import org.openqa.selenium.WebElement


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

   
// ===== FIRST PROCEED TO CHECKOUT: CART → CHECKOUT =====

TestObject proceedBtn = findTestObject(
	'cancel order/Page_1 new message/button_Proceed To Checkout'
)

UIActions.waitForElementPresent(proceedBtn, 10)

WebElement proceedElement = UIActions.findWebElement(proceedBtn, 10)

// Scroll to button
UIActions.executeJavaScript(
	"arguments[0].scrollIntoView({block: 'center'});",
	[proceedElement]
)

UIActions.delay(2)

// Click using JavaScript (diagnostic workaround)
UIActions.executeJavaScript(
	"arguments[0].click();",
	[proceedElement]
)

// Verify checkout opened
TestObject todayDelivery = new TestObject()

todayDelivery.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
)

assert UIActions.verifyElementPresent(todayDelivery, 10) :
	"Checkout page did not open"

UIActions.comment("Checkout page opened successfully")
		// ===== FIRST PROCEED TO CHECKOUT: CART → CHECKOUT =====

		UIActions.scrollToElement(
			findTestObject('cancel order/Page_1 new message/div_Today Delivery'), 10
		)

		boolean isTodaySelected = false

		// ===== TODAY DELIVERY =====

		TestObject today = new TestObject()

		today.addProperty("xpath", ConditionType.EQUALS,
			"//div[@role='option' and .//div[contains(text(),'Today Delivery')]]")

		boolean todayAvailable =
			UIActions.verifyElementPresent(today, 3) &&
			UIActions.verifyElementClickable(today)

		if (todayAvailable) {

			UIActions.comment("✅ Today Delivery selected")

			UIActions.click(today)

			isTodaySelected = true

		} else {

			UIActions.comment("⚠️ Today disabled → Schedule Delivery")

			// ===== SCHEDULE DELIVERY =====

			TestObject schedule = new TestObject()

			schedule.addProperty("xpath", ConditionType.EQUALS,
				"//div[@role='option' and .//div[contains(text(),'Schedule Delivery')]]")

			UIActions.click(schedule)

			// ===== SELECT FIRST AVAILABLE CALENDAR DATE ONLY =====

			TestObject dateObj = new TestObject()

			dateObj.addProperty("xpath", ConditionType.EQUALS,
				"(//div[contains(@class,'v-date-picker-month__day')]/button[not(@disabled) and not(contains(@class,'v-btn--disabled'))])[1]"
			)

			WebElement firstAvailableDate = UIActions.findWebElement(dateObj, 10)

			assert firstAvailableDate != null :
				"No available scheduled delivery date found"

			String selectedDate = firstAvailableDate.getAttribute("aria-label")

			UIActions.comment("📅 Selecting first available date: " + selectedDate)

			firstAvailableDate.click()

			UIActions.delay(2)

			UIActions.comment("✅ Scheduled delivery date selected")

			// ===== OLD DATE + TIME SLOT FLOW (KEEP FOR FUTURE USE) =====

			/*
			TestObject dateObj = new TestObject()

			dateObj.addProperty("xpath", ConditionType.EQUALS,
				"//div[contains(@class,'v-date-picker-table')]//button[not(@disabled)]"
			)

			List<WebElement> dates = UIActions.findWebElements(dateObj, 10)

			boolean booked = false

			for (WebElement date : dates) {

				String dateText = date.getText()

				if (dateText == null || !dateText.isNumber()) {
					continue
				}

				UIActions.comment("📅 Trying date: " + dateText)

				date.click()

				UIActions.delay(2)

				TestObject slotObj = new TestObject()

				slotObj.addProperty("xpath", ConditionType.EQUALS,
					"//div[@role='listbox']//div[@role='option' and not(contains(@class,'disabled'))]"
				)

				List<WebElement> slots = UIActions.findWebElements(slotObj, 5)

				for (WebElement slot : slots) {

					String label = slot.getText()

					if (label.contains("Morning") ||
						label.contains("Afternoon") ||
						label.contains("Evening")) {

						UIActions.comment("⏰ Selected slot: " + label + " on " + dateText)

						slot.click()

						booked = true

						break
					}
				}

				if (booked) {
					break
				}
			}
			*/

		}

		// ===== SECOND PROCEED TO CHECKOUT: CHECKOUT → PAYMENT =====

		if (isTodaySelected) {

			UIActions.comment("➡️ Today Delivery → Proceed to Payment")

		} else {

			UIActions.comment("➡️ Schedule Delivery → Date only → Proceed to Payment")

			// ===== OLD CONTINUE FLOW (KEEP FOR FUTURE USE) =====

			/*
			UIActions.comment("➡️ Schedule → Continue → Checkout")

			TestObject continueBtn = new TestObject()

			continueBtn.addProperty("xpath", ConditionType.EQUALS,
				"//button[.//span[normalize-space()='Continue']]"
			)

			UIActions.click(continueBtn)
			*/
		}

		// Both delivery options proceed to payment

		UIActions.click(
			findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout')
		)

		// ===== PLACE ORDER =====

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

        UIActions.comment("⚠️ Wallet is enabled → disabling it")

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





