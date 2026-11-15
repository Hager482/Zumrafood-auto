package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType

import framework.UIActions

import org.openqa.selenium.Keys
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

    if (!couponCode || couponCode.isEmpty()) {
        throw new Exception("❌ ERROR: No coupon code provided and clipboard is empty!")
    }

    UIActions.comment("✅ Using Coupon Code: ${couponCode}")

    openCartAndCheckout()

    boolean isToday = selectDelivery()

    if (!isToday) {

        TestObject continueBtn = new TestObject()
        continueBtn.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//button[.//span[normalize-space()='Continue']]"
        )

        UIActions.click(continueBtn)
    }

    UIActions.click(
        findTestObject(
            'cancel order/Page_1 new message/button_Proceed To Checkout'
        )
    )

    // Apply the coupon
    applyCouponFromClipboard(couponCode)

    placeOrder()
}


// ================= CART =================
def openCartAndCheckout() {

    UIActions.click(
        findTestObject(
            'Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'
        )
    )

    // Hide any iframe that may block interaction
    UIActions.hideIframes()

    UIActions.click(
        findTestObject(
            'cancel order/Page_1 new message/button_Proceed To Checkout'
        )
    )
}


// ================= DELIVERY =================
def selectDelivery() {

    UIActions.scrollToElement(
        findTestObject(
            'cancel order/Page_1 new message/div_Today Delivery'
        ),
        10
    )

    TestObject today = new TestObject()

    today.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "//div[@role='option' and .//div[contains(text(),'Today Delivery')]]"
    )

    if (UIActions.verifyElementPresent(today, 3)) {

        UIActions.click(today)

        return true
    }

    TestObject schedule = new TestObject()

    schedule.addProperty(
        "xpath",
        ConditionType.EQUALS,
        "//div[@role='option' and .//div[contains(text(),'Schedule Delivery')]]"
    )

    UIActions.click(schedule)

    return false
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


    // Remove any existing coupon
    if (UIActions.verifyElementPresent(removeBtn, 3)) {

        UIActions.click(removeBtn)

        UIActions.delay(1)

        UIActions.comment("✓ Removed existing coupon")
    }


    // Type the coupon code
    UIActions.setText(promoField, code)

    UIActions.delay(1)

    UIActions.sendKeys(
        promoField,
        Keys.chord(Keys.TAB)
    )

    UIActions.delay(1)


    // Click Apply button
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


    TestObject successMsg = findTestObject(
        'cancel order/Page_1 new message/span_Your order has been received'
    )

    UIActions.waitForElementPresent(
        successMsg,
        10
    )


    UIActions.verifyMatch(
        UIActions.getText(successMsg),
        "(?s).*Your order has been received.*",
        true
    )


    UIActions.comment(
        "✅ Order placed successfully with redeemed coupon!"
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
