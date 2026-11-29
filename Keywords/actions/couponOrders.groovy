
package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import framework.UIActions
import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

class CouponOrders {

    // ================= MAIN FLOW =================

    @Keyword
    def placeOrdercoupon(String couponType, double value, String couponCode) {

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
            findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout')
        )

        // ===== APPLY COUPON =====

        applyCoupon(couponCode)

        // ===== VERIFY COUPON CALCULATION =====

        verifyCouponCalculationWithTotal(couponType, value)

        // ===== PLACE ORDER =====

        placeOrder()
    }


    // ================= CART =================

    def openCartAndCheckout() {

        // ===== OPEN CART =====

        UIActions.click(
            findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img')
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

        // Scroll to delivery options

        UIActions.scrollToElement(
            findTestObject('cancel order/Page_1 new message/div_Today Delivery'),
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

        return isTodaySelected
    }


    // ================= APPLY COUPON =================

    @Keyword
    def applyCoupon(String code) {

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

        // Remove existing coupon if present

        if (UIActions.verifyElementPresent(removeBtn, 3)) {

            UIActions.click(removeBtn)

            UIActions.delay(1)
        }

        // Enter coupon code

        UIActions.setText(promoField, code)

        UIActions.sendKeys(promoField, Keys.chord(Keys.TAB))

        // Apply coupon

        UIActions.click(applyBtn)
    }


    // ================= VERIFY COUPON =================

    @Keyword
    def verifyCouponCalculationWithTotal(String couponType, double value) {

        TestObject subtotalObj = new TestObject()

        subtotalObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "(//p[normalize-space()='Subtotal']/following-sibling::p)[1]"
        )

        TestObject discountObj = new TestObject()

        discountObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//p[normalize-space(.)='Discount']/following-sibling::p[1]"
        )

        TestObject totalObj = new TestObject()

        totalObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//span[normalize-space()='Total']/following-sibling::span"
        )

        TestObject deliveryObj = new TestObject()

        deliveryObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//p[contains(text(),'Delivery')]/following-sibling::p"
        )

        TestObject itemsObj = new TestObject()

        itemsObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//p[contains(text(),'Items')]/following-sibling::p"
        )

        UIActions.waitForElementVisible(subtotalObj, 10)

        double subtotal = parse(UIActions.getText(subtotalObj))

        double discount = parse(UIActions.getText(discountObj))

        double total = parse(UIActions.getText(totalObj))

        double delivery = 0

        if (UIActions.verifyElementPresent(deliveryObj, 3)) {

            delivery = parse(UIActions.getText(deliveryObj))
        }

        double itemsCount = 1

        if (UIActions.verifyElementPresent(itemsObj, 3)) {

            itemsCount = parse(UIActions.getText(itemsObj))
        }

        UIActions.comment("🧾 Subtotal = " + subtotal)
        UIActions.comment("🚚 Delivery = " + delivery)
        UIActions.comment("📦 Items = " + itemsCount)
        UIActions.comment("🎟️ Discount = " + discount)
        UIActions.comment("💰 Total = " + total)
        UIActions.comment("📌 Type = " + couponType)

        double expectedDiscount = 0

        switch (couponType.toLowerCase()) {

            case "percentage":

                expectedDiscount = subtotal * value

                break

            case "fixed_cart":

                expectedDiscount = value

                break

            case "fixed_product":

                expectedDiscount = value * itemsCount

                break

            default:

                throw new Exception("❌ Invalid coupon type: " + couponType)
        }

        double expectedTotal = (subtotal + delivery) - expectedDiscount

        double tolerance = 0.5

        assert Math.abs(discount - expectedDiscount) < tolerance :
            "❌ Discount mismatch → Expected: " + expectedDiscount + " Actual: " + discount

        assert Math.abs(total - expectedTotal) < tolerance :
            "❌ Total mismatch → Expected: " + expectedTotal + " Actual: " + total

        UIActions.comment("✅ Coupon validation PASSED")
    }


    // ================= PLACE ORDER =================

    
    // ================= PLACE ORDER =================

    def placeOrder() {

        UIActions.click(
            findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Place Order')
        )

        UIActions.click(
            findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order')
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

        UIActions.comment("SUCCESS: Order successfully placed")
        UIActions.comment("SUCCESS: Confirmation notification detected")
    }


    // ================= UTIL =================

    double parse(String text) {

        return Double.parseDouble(text.replaceAll("[^0-9.]", ""))
    }
}
