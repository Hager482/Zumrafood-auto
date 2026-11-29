
package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import framework.UIActions
import org.openqa.selenium.WebElement

class handlepopupaddress {

    @Keyword
    def handleAddressPopup() {

        TestObject popup = new TestObject()
        popup.addProperty("xpath", ConditionType.EQUALS,
            "//h3[contains(.,'add your address')]")

        if (!UIActions.verifyElementPresent(popup, 5, "Verify Address Popup")) {
            UIActions.comment("No address popup - Address already exists")
            return false
        }

        UIActions.comment("Address popup detected")

        setText("title", "Home")
        setText("full_name", "Test User")
        setText("phone_number", "01000000000")
        setText("street", "Nasr City Street")
        setText("building", "10")
        setText("floor", "3")
        setText("flat", "12")

        TestObject map = new TestObject()
        map.addProperty("xpath", ConditionType.EQUALS,
            "//div[contains(@class,'leaflet-container')]")

        UIActions.waitForElementClickable(map, 10, "Wait For Map")
        UIActions.click(map, "Click Map")

        TestObject addBtn = new TestObject()
        addBtn.addProperty("xpath", ConditionType.EQUALS,
            "//button[.//span[contains(.,'Add New Address')]]")

        UIActions.waitForElementClickable(addBtn, 10, "Wait For Add Address")
        UIActions.click(addBtn, "Add New Address")

        UIActions.comment("Address submitted")

        // Wait until popup disappears
        UIActions.verifyElementNotPresent(
            popup, 15, "Verify Address Popup Closed"
        )

        return true
    }

    def setText(String name, String value) {

        TestObject input = new TestObject()
        input.addProperty("xpath", ConditionType.EQUALS,
            "//input[@name='" + name + "']")

        UIActions.setText(input, value, "Enter " + name)
    }


    @Keyword
    def placeOrder() {
		
		// ===== OPEN CART =====
		UIActions.click(findTestObject(
			'Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'
		))
		
		// ===== FIRST PROCEED: CART → CHECKOUT =====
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
		
		UIActions.comment("First Proceed To Checkout clicked")
		
		// ===== HANDLE ADDRESS POPUP IF IT APPEARS =====
		handleAddressPopup()
		
		// ===== VERIFY CHECKOUT PAGE =====
		TestObject todayDelivery = new TestObject()
		
		todayDelivery.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
		)
		
		assert UIActions.verifyElementPresent(todayDelivery, 10) :
			"Checkout page did not open"
		
		UIActions.comment("Checkout page opened successfully")

    

todayDelivery.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
)

assert UIActions.verifyElementPresent(todayDelivery, 10) :
    "Checkout page did not open"

UIActions.comment("Checkout page opened successfully")
      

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

// ===== PLACE ORDER =====

UIActions.click(findTestObject(
    'cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Place Order'
))

UIActions.click(findTestObject(
    'cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order'
))

// ===== VERIFY SUCCESS =====

// ===== VERIFY ORDER SUCCESS =====

// ===== VERIFY ORDER SUCCESS =====

TestObject successMsg = new TestObject()

successMsg.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//*[contains(.,'Your order has been received')]"
)

// Wait until the notification appears
boolean orderSuccess = UIActions.verifyElementPresent(successMsg, 10)

assert orderSuccess :
    "Order success notification was not displayed"

UIActions.comment("SUCCESS: Order successfully placed")
UIActions.comment("SUCCESS: Confirmation notification detected")

return

}
}