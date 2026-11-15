package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import framework.UIActions
import org.openqa.selenium.Keys

class CouponOrders {

    // ================= MAIN FLOW =================
    @Keyword
    def placeOrdercoupon(String couponType, double value, String couponCode) {

        openCartAndCheckout()

        boolean isToday = selectDelivery()

        if (!isToday) {
            TestObject continueBtn = new TestObject()
            continueBtn.addProperty("xpath", ConditionType.EQUALS,
                "//button[.//span[normalize-space()='Continue']]")

            UIActions.click(continueBtn)
        }

        UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))

        applyCoupon(couponCode)

        verifyCouponCalculationWithTotal(couponType, value)

        placeOrder()
    }

    // ================= CART =================
    def openCartAndCheckout() {

        UIActions.click(findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'))

        UIActions.executeJavaScript("""
            document.querySelectorAll('iframe').forEach(function(f){
                f.style.display='none';
                f.style.pointerEvents='none';
                f.style.visibility='hidden';
            });
        """, null)

        UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))
    }

    // ================= DELIVERY =================
    def selectDelivery() {

        UIActions.scrollToElement(findTestObject('cancel order/Page_1 new message/div_Today Delivery'), 10)

        TestObject today = new TestObject()
        today.addProperty("xpath", ConditionType.EQUALS,
            "//div[@role='option' and .//div[contains(text(),'Today Delivery')]]")

        if (UIActions.verifyElementPresent(today, 3)) {
            UIActions.click(today)
            return true
        }

        TestObject schedule = new TestObject()
        schedule.addProperty("xpath", ConditionType.EQUALS,
            "//div[@role='option' and .//div[contains(text(),'Schedule Delivery')]]")

        UIActions.click(schedule)
        return false
    }

    // ================= APPLY COUPON =================
    @Keyword
    def applyCoupon(String code) {

        TestObject promoField = new TestObject()
        promoField.addProperty("xpath", ConditionType.EQUALS,
            "//input[@placeholder='Have a promo code?']")

        TestObject applyBtn = new TestObject()
        applyBtn.addProperty("xpath", ConditionType.EQUALS,
            "//button[.//span[normalize-space()='Apply']]")

        TestObject removeBtn = new TestObject()
        removeBtn.addProperty("xpath", ConditionType.EQUALS,
            "//span[normalize-space()='Remove']")

        if (UIActions.verifyElementPresent(removeBtn, 3)) {
            UIActions.click(removeBtn)
            UIActions.delay(1)
        }

        UIActions.setText(promoField, code)
        UIActions.sendKeys(promoField, Keys.chord(Keys.TAB))

        UIActions.click(applyBtn)
    }

    // ================= VERIFY COUPON =================
    @Keyword
    def verifyCouponCalculationWithTotal(String couponType, double value) {

        TestObject subtotalObj = new TestObject()
        subtotalObj.addProperty("xpath", ConditionType.EQUALS,
            "(//p[normalize-space()='Subtotal']/following-sibling::p)[1]")

        TestObject discountObj = new TestObject()
        discountObj.addProperty("xpath", ConditionType.EQUALS,
            "//p[normalize-space(.)='Discount']/following-sibling::p[1]")

        TestObject totalObj = new TestObject()
        totalObj.addProperty("xpath", ConditionType.EQUALS,
            "//span[normalize-space()='Total']/following-sibling::span")

        TestObject deliveryObj = new TestObject()
        deliveryObj.addProperty("xpath", ConditionType.EQUALS,
            "//p[contains(text(),'Delivery')]/following-sibling::p")

        TestObject itemsObj = new TestObject()
        itemsObj.addProperty("xpath", ConditionType.EQUALS,
            "//p[contains(text(),'Items')]/following-sibling::p")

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
    def placeOrder() {

        UIActions.click(findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Place Order'))
        UIActions.click(findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order'))

        TestObject successMsg = findTestObject('cancel order/Page_1 new message/span_Your order has been received')

        UIActions.waitForElementPresent(successMsg, 10)

        UIActions.verifyMatch(
            UIActions.getText(successMsg),
            "(?s).*Your order has been received.*",
            true
        )
    }

    // ================= UTIL =================
    double parse(String text) {
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""))
    }
}