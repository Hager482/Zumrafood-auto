package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import framework.UIActions
import org.openqa.selenium.WebElement

class OrderActions {

    @Keyword
    def placeOrder() {

        // ===== OPEN CART =====
        UIActions.click(findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'))

        // ===== REMOVE IFRAME OVERLAY =====
        UIActions.executeJavaScript("""
            document.querySelectorAll('iframe').forEach(function(f){
                f.style.display='none';
                f.style.pointerEvents='none';
                f.style.visibility='hidden';
            });
        """, null)

        UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))

        UIActions.scrollToElement(findTestObject('cancel order/Page_1 new message/div_Today Delivery'), 10)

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

            // ===== DATE + SLOT =====
            TestObject dateObj = new TestObject()
            dateObj.addProperty("xpath", ConditionType.EQUALS,
                "//div[contains(@class,'v-date-picker-table')]//button[not(@disabled)]")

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
                    "//div[@role='listbox']//div[@role='option' and not(contains(@class,'disabled'))]")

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
        }

        // ===== NEXT STEP =====
        if (isTodaySelected) {

            UIActions.comment("➡️ Today → Direct Checkout")

            UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))

        } else {

            UIActions.comment("➡️ Schedule → Continue → Checkout")

            TestObject continueBtn = new TestObject()
            continueBtn.addProperty("xpath", ConditionType.EQUALS,
                "//button[.//span[normalize-space()='Continue']]")

            UIActions.click(continueBtn)

            UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))
        }

        // ===== PLACE ORDER =====
        UIActions.click(findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Place Order'))

        UIActions.click(findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order'))

        // ===== ASSERTION =====
        TestObject successMsg =
            findTestObject('cancel order/Page_1 new message/span_Your order has been received')

        UIActions.waitForElementPresent(successMsg, 10)

        UIActions.verifyMatch(
            UIActions.getText(successMsg),
            "(?s).*Your order has been received.*",
            true
        )
    }
}