
package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType

import framework.UIActions

import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import java.awt.Toolkit
import java.awt.datatransfer.DataFlavor

class OrderWithRedeemCoupon {

    // ================= MAIN FLOW - ACCEPT COUPON CODE DIRECTLY =================

    @Keyword
    def placeOrderWithRedeemedCoupon(String couponCode = null) {

        // If coupon not provided, try to get from clipboard

        if (!couponCode) {
            couponCode = getClipboardContent()
        }

        if (!couponCode || couponCode.trim().isEmpty()) {
            throw new Exception(
                "❌ ERROR: No coupon code provided and clipboard is empty!"
            )
        }

        UIActions.comment("✅ Using Coupon Code: ${couponCode}")

        // ===== OPEN CART AND CHECKOUT =====

        openCartAndCheckout()

        // ===== SELECT DELIVERY =====

        boolean isTodaySelected = selectDelivery()

        // ===== SECOND PROCEED TO CHECKOUT =====

        if (isTodaySelected) {

            UIActions.comment("➡️ Today Delivery → Proceed to Payment")

        } else {

            UIActions.comment("➡️ Schedule Delivery → Date only → Proceed to Payment")
        }

        UIActions.click(
            findTestObject(
                'cancel order/Page_1 new message/button_Proceed To Checkout'
            )
        )

        // ===== APPLY REDEEMED COUPON =====

        applyCouponFromClipboard(couponCode)

        // ===== PLACE ORDER =====

        placeOrder()
    }


    // ================= CART =================

    def openCartAndCheckout() {

        // ===== OPEN CART =====

        UIActions.click(
            findTestObject(
                'Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'
            )
        )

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

        // Click using JavaScript

        UIActions.executeJavaScript(
            "arguments[0].click();",
            [proceedElement]
        )

        // ===== VERIFY CHECKOUT OPENED =====

        TestObject todayDelivery = new TestObject()

        todayDelivery.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
        )

        assert UIActions.verifyElementPresent(todayDelivery, 10) :
            "Checkout page did not open"

        UIActions.comment("Checkout page opened successfully")
    }


    // ================= DELIVERY =================

    def selectDelivery() {

        UIActions.scrollToElement(
            findTestObject(
                'cancel order/Page_1 new message/div_Today Delivery'
            ),
            10
        )

        boolean isTodaySelected = false

        // ===== TODAY DELIVERY =====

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

            UIActions.comment("✅ Today Delivery selected")

            UIActions.click(today)

            isTodaySelected = true

        } else {

            UIActions.comment("⚠️ Today disabled → Schedule Delivery")

            // ===== SCHEDULE DELIVERY =====

            TestObject schedule = new TestObject()

            schedule.addProperty(
                "xpath",
                ConditionType.EQUALS,
                "//div[@role='option' and .//div[contains(text(),'Schedule Delivery')]]"
            )

            UIActions.click(schedule)

            // ===== SELECT FIRST AVAILABLE CALENDAR DATE ONLY =====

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

            UIActions.comment(
                "📅 Selecting first available date: " + selectedDate
            )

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

        return isTodaySelected
    }


    // ================= APPLY COUPON =================

    @Keyword
    def applyCouponFromClipboard(String code) {

        TestObject promoField = new TestObject()

        promoField.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//input[@placeholder='Have a promo code?']"
        )

        TestObject applyBtn = new TestObject()

        applyBtn.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//button[.//span[normalize-space()='Apply']]"
        )

        TestObject removeBtn = new TestObject()

        removeBtn.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//span[normalize-space()='Remove']"
        )

        // ===== REMOVE ANY EXISTING COUPON =====

        if (UIActions.verifyElementPresent(removeBtn, 3)) {

            UIActions.click(removeBtn)

            UIActions.delay(1)

            UIActions.comment("✓ Removed existing coupon")
        }

        // ===== TYPE THE COUPON CODE =====

        UIActions.setText(promoField, code)

        UIActions.delay(1)

        UIActions.sendKeys(
            promoField,
            Keys.chord(Keys.TAB)
        )

        UIActions.delay(1)

        // ===== CLICK APPLY =====

        UIActions.click(applyBtn)

        UIActions.delay(2)

        UIActions.comment("✓ Applied Coupon: ${code}")
    }


    // ================= PLACE ORDER =================

    def placeOrder() {

        UIActions.click(
            findTestObject(
                'cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Place Order'
            )
        )

        UIActions.click(
            findTestObject(
                'cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order'
            )
        )

        // ===== VERIFY SUCCESS =====

        TestObject successMsg = new TestObject()

        successMsg.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//*[contains(normalize-space(.),'Your order has been received')]"
        )

        boolean orderSuccess = UIActions.verifyElementPresent(successMsg, 15)

        assert orderSuccess :
            "Order success notification was not displayed"

        UIActions.comment(
            "✅ Order placed successfully with redeemed coupon!"
        )

        UIActions.comment(
            "SUCCESS: Confirmation notification detected"
        )
    }


    // ================= GET CLIPBOARD CONTENT =================

    @Keyword
    String getClipboardContent() {

        try {

            Toolkit toolkit = Toolkit.getDefaultToolkit()

            java.awt.datatransfer.Clipboard clipboard =
                toolkit.getSystemClipboard()

            java.awt.datatransfer.Transferable contents =
                clipboard.getContents(null)

            if (
                contents != null &&
                contents.isDataFlavorSupported(DataFlavor.stringFlavor)
            ) {

                String text =
                    (String) contents.getTransferData(
                        DataFlavor.stringFlavor
                    )

                return text.trim()
            }

        } catch (Exception e) {

            UIActions.comment(
                "⚠️ Warning: Could not read clipboard - " + e.getMessage()
            )

            return ""
        }

        return ""
    }
}
