package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType

import framework.UIActions

import com.kms.katalon.core.webui.driver.DriverFactory

import org.openqa.selenium.*
import java.util.List

class OrderWithRedeemOOSHandling {


// ================= MAIN FLOW =================
@Keyword
def placeRedeemOrderWithOOSCheck() {

    WebDriver driver = DriverFactory.getWebDriver()

    openCart()
    cleanCart(driver)
    proceedToCheckoutWithRetry(driver)

    // Final guard - don't place order if OOS warning still present
    if (isWarningPresent()) {

        throw new Exception(
            "❌ OOS items still present after retry — aborting order placement"
        )
    }

    handleDelivery()
    placeOrder()
}


// ================= OPEN CART =================
def openCart() {

    UIActions.click(
        findTestObject(
            'Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'
        )
    )

    // Give the cart page time to render
    UIActions.delay(2)
}


// ================= CLEAN CART (ROW-LEVEL DEDUP FIX) =================
def cleanCart(WebDriver driver) {

    int loop = 0

    while (loop < 5) {

        loop++

        /*
         * Select OOS cart-item ROWS instead of raw "Notify me" buttons.
         * This avoids double-counting hidden mobile/desktop buttons.
         */
        List<WebElement> cartItems =
            driver.findElements(
                By.xpath(
                    "//div[contains(@class,'cart-item-cover')]" +
                    "[.//button[.//span[contains(normalize-space(),'Notify me')]]]"
                )
            ).findAll {
                it.isDisplayed()
            }.unique {
                it.getAttribute("outerHTML")?.hashCode()
            }

        UIActions.comment(
            "🛒 TOTAL OOS ITEMS = " + cartItems.size()
        )

        if (cartItems.isEmpty()) {
            break
        }

        int removed = 0

        for (WebElement cartItem : cartItems) {

            try {

                /*
                 * Only search inside THIS cart item row.
                 */
                List<WebElement> removeBtns =
                    cartItem.findElements(
                        By.xpath(
                            ".//button[" +
                            ".//span[contains(normalize-space(),'Remove')]" +
                            " or " +
                            ".//img[contains(@src,'delete')]" +
                            "]"
                        )
                    ).findAll {
                        it.isDisplayed()
                    }

                if (!removeBtns.isEmpty()) {

                    WebElement removeButton = removeBtns.get(0)

                    /*
                     * Keep direct Selenium JavaScript click here because
                     * this is a WebElement, not a TestObject.
                     */
                    ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].click();",
                        removeButton
                    )

                    removed++

                    UIActions.comment(
                        "❌ Removed OOS item"
                    )

                    UIActions.delay(1)

                } else {

                    UIActions.comment(
                        "⚠️ No visible Remove button found for this OOS row"
                    )
                }

            } catch (Exception e) {

                UIActions.comment(
                    "⚠️ Skip one item (stale or not clickable)"
                )
            }
        }

        UIActions.comment(
            "🧹 Removed in this loop = " + removed
        )

        UIActions.delay(2)
    }
}


// ================= CHECKOUT + RETRY =================
def proceedToCheckoutWithRetry(WebDriver driver) {

    UIActions.click(
        findTestObject(
            'cancel order/Page_1 new message/button_Proceed To Checkout'
        )
    )

    UIActions.delay(2)

    if (isWarningPresent()) {

        UIActions.comment(
            "⚠️ OOS warning detected"
        )

        cleanCart(driver)

        UIActions.delay(2)

        UIActions.click(
            findTestObject(
                'cancel order/Page_1 new message/button_Proceed To Checkout'
            )
        )

        UIActions.comment(
            "🔁 Checkout retried after cleanup"
        )
    }
}


// ================= WARNING CHECK =================
def isWarningPresent() {

    TestObject warning = new TestObject()

    /*
     * Case-insensitive match for "out of stock".
     */
    warning.addProperty(
        "xpath",
        ConditionType.CONTAINS,
        "//*[contains(translate(text()," +
        "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
        "'abcdefghijklmnopqrstuvwxyz')," +
        "'out of stock')]"
    )

    return UIActions.verifyElementPresent(
        warning,
        3
    )
}


// ================= DELIVERY =================
def handleDelivery() {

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
        "//div[@role='option' and " +
        ".//div[contains(text(),'Today Delivery')]]"
    )


    boolean todayAvailable =
        UIActions.verifyElementPresent(today, 3) &&
        UIActions.verifyElementClickable(today)


    if (todayAvailable) {

        UIActions.comment(
            "✅ Today Delivery selected"
        )

        UIActions.click(today)

        isTodaySelected = true

    } else {

        UIActions.comment(
            "⚠️ Today disabled → Schedule Delivery"
        )


        // ===== SCHEDULE DELIVERY =====
        TestObject schedule = new TestObject()

        schedule.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//div[@role='option' and " +
            ".//div[contains(text(),'Schedule Delivery')]]"
        )

        UIActions.click(schedule)


        // ===== DATE + SLOT =====
        TestObject dateObj = new TestObject()

        dateObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//div[contains(@class,'v-date-picker-table')]" +
            "//button[not(@disabled)]"
        )


        List<WebElement> dates =
            UIActions.findWebElements(
                dateObj,
                10
            )


        boolean booked = false


        for (WebElement date : dates) {

            String dateText = date.getText()

            if (
                dateText == null ||
                !dateText.isNumber()
            ) {
                continue
            }


            UIActions.comment(
                "📅 Trying date: " + dateText
            )

            date.click()

            UIActions.delay(2)


            TestObject slotObj = new TestObject()

            slotObj.addProperty(
                "xpath",
                ConditionType.EQUALS,
                "//div[@role='listbox']" +
                "//div[@role='option' and " +
                "not(contains(@class,'disabled'))]"
            )


            List<WebElement> slots =
                UIActions.findWebElements(
                    slotObj,
                    5
                )


            for (WebElement slot : slots) {

                String label = slot.getText()


                if (
                    label.contains("Morning") ||
                    label.contains("Afternoon") ||
                    label.contains("Evening")
                ) {

                    UIActions.comment(
                        "⏰ Selected slot: " +
                        label +
                        " on " +
                        dateText
                    )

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

        UIActions.comment(
            "➡️ Today → Direct Checkout"
        )

        UIActions.click(
            findTestObject(
                'cancel order/Page_1 new message/button_Proceed To Checkout'
            )
        )

    } else {

        UIActions.comment(
            "➡️ Schedule → Continue → Checkout"
        )


        TestObject continueBtn = new TestObject()

        continueBtn.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//button[.//span[normalize-space()='Continue']]"
        )


        UIActions.click(continueBtn)


        UIActions.click(
            findTestObject(
                'cancel order/Page_1 new message/button_Proceed To Checkout'
            )
        )
    }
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


    TestObject successMsg =
        findTestObject(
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
}


}
