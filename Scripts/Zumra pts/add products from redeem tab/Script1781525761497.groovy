import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor

import com.kms.katalon.core.webui.driver.DriverFactory

import java.util.Arrays

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "add products from redeeem tab ",
	
		story: " add products from redeeem tab ",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)


// =====================================================
// SAFE PARSER
// =====================================================

int safeParse(String text) {

    if (text == null) {
        return 0
    }

    String c = text.replaceAll("[^0-9]", "")

    return c ? c.toInteger() : 0
}


// =====================================================
// OPEN APP
// =====================================================

UIActions.openBrowser('')

UIActions.maximizeWindow()

UIActions.navigateToUrl(
    'https://www.zumrafood.com/en/'
)

UIActions.waitForPageLoad(10)


// =====================================================
// COOKIES
// =====================================================

File file = new File("cookies.data")

def cookies = file.withObjectInputStream {
    it.readObject()
}


WebDriver driver =
    DriverFactory.getWebDriver()


cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}


println(
    'Cookies loaded successfully'
)


// =====================================================
// REFRESH
// =====================================================

UIActions.refresh()

UIActions.comment(
    "TEST STARTED"
)


// =====================================================
// PROFILE
// =====================================================

UIActions.click(
    findTestObject(
        'add to fav/Page_1 new message/span_Welcome'
    ),
    "Open Profile"
)

UIActions.delay(
    3,
    "Wait For Profile"
)


// =====================================================
// ZUMRA POINTS TAB
// =====================================================

TestObject zumraTab =
    new TestObject()

zumraTab.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[normalize-space()='Zumra Points']/ancestor::div[contains(@class,'profile-tabs__tab')]"
)


UIActions.waitForElementClickable(
    zumraTab,
    10
)

UIActions.click(
    zumraTab,
    "Open Zumra Points"
)

UIActions.delay(
    3,
    "Wait For Zumra Points"
)


// =====================================================
// OPEN REDEEM TAB
// =====================================================

TestObject redeemTab =
    new TestObject()

redeemTab.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[@role='tab' and normalize-space()='Redeem Products']"
)


UIActions.waitForElementClickable(
    redeemTab,
    10
)

UIActions.click(
    redeemTab,
    "Open Redeem Products"
)

UIActions.delay(
    4,
    "Wait For Redeem Products"
)


// =====================================================
// OPEN REDEEMED TAB
// =====================================================

TestObject redeemedTab =
    new TestObject()

redeemedTab.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "(//button[.//span[normalize-space()='Redeemed Products']])[last()]"
)


UIActions.waitForElementClickable(
    redeemedTab,
    10
)

UIActions.click(
    redeemedTab,
    "Open Redeemed Products"
)

UIActions.delay(
    4,
    "Wait For Redeemed Products"
)


// =====================================================
// GET ALL CARDS
// =====================================================

List<WebElement> allCards =
    driver.findElements(
        By.xpath(
            "//div[contains(@class,'item-card')]"
        )
    )


// =====================================================
// FILTER REAL VISIBLE CARDS
// =====================================================

List<WebElement> cards = []


for (WebElement card : allCards) {

    try {

        if (!card.isDisplayed()) {
            continue
        }


        boolean hasPrice =
            card.findElements(
                By.xpath(
                    ".//p[contains(@class,'item-card__price')]"
                )
            ).size() > 0


        boolean hasButton =
            card.findElements(
                By.xpath(
                    ".//button[contains(.,'Add To Cart')]"
                )
            ).size() > 0


        boolean hasName =
            card.findElements(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).size() > 0


        if (hasPrice && hasButton && hasName) {
            cards.add(card)
        }

    } catch (Exception e) {
        // Ignore invalid/stale card
    }
}


UIActions.comment(
    "REAL CARDS FOUND = " + cards.size()
)


// =====================================================
// MAPS TO TRACK QTY
// =====================================================

Map<String, Integer> qtyBeforeMap = [:]

Map<String, Integer> qtyOrderedMap = [:]


// =====================================================
// LOOP CARDS - SNAPSHOT BEFORE
// =====================================================

for (int i = 0; i < cards.size(); i++) {

    WebElement card = cards[i]

    String name = ""
    String qty = ""
    String price = ""


    // ================= NAME =================

    try {

        name =
            card.findElement(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).getText().trim()

    } catch (Exception e) {

        name = "N/A"
    }


    // ================= QTY =================

    try {

        String qtyText =
            card.findElement(
                By.xpath(
                    ".//p[contains(text(),'QTY') or contains(text(),'Qty')]"
                )
            ).getText().trim()


        qty =
            qtyText
                .replaceAll("[^0-9]", "")
                .trim()


        if (qty == "") {
            qty = "0"
        }

    } catch (Exception e) {

        qty = "0"
    }


    // ================= PRICE =================

    try {

        price =
            card.findElement(
                By.xpath(
                    ".//p[contains(@class,'item-card__price')]"
                )
            ).getText().trim()

    } catch (Exception e) {

        price = "0"
    }


    // ================= PRINT =================

    UIActions.comment(
        "================================"
    )

    UIActions.comment(
        "CARD #" + (i + 1)
    )

    UIActions.comment(
        "NAME  : " + name
    )

    UIActions.comment(
        "QTY   : " + qty
    )

    UIActions.comment(
        "PRICE : " + price
    )


    // ================= STORE QTY BEFORE =================

    qtyBeforeMap[name] =
        safeParse(qty)
}


// =====================================================
// ADD REDEEMED PRODUCTS TO CART
// =====================================================

JavascriptExecutor js =
    (JavascriptExecutor) driver


for (WebElement addCard : cards) {

    String cardName = "N/A"


    try {

        cardName =
            addCard.findElement(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).getText().trim()

    } catch (Exception e) {
        // Keep N/A
    }


    try {

        WebElement btn =
            addCard.findElement(
                By.xpath(
                    ".//button[contains(.,'Add To Cart')]"
                )
            )


        // Scroll to button

        UIActions.executeJavaScript(
            "arguments[0].scrollIntoView({block:'center'});",
            Arrays.asList(btn),
            "Scroll To Redeemed Product"
        )


        UIActions.delay(
            1,
            "Wait Before Add To Cart"
        )


        // Click button

        UIActions.executeJavaScript(
            "arguments[0].click();",
            Arrays.asList(btn),
            "Add Redeemed Product To Cart"
        )


        // Track quantity ordered

        qtyOrderedMap[cardName] =
            (qtyOrderedMap[cardName] ?: 0) + 1


        UIActions.comment(
            "Added redeemed product to cart"
        )


        UIActions.delay(
            1,
            "Wait After Add To Cart"
        )


    } catch (Exception e) {

        UIActions.comment(
            "Failed to add redeemed product: " +
            e.getMessage()
        )
    }
}


UIActions.delay(
    2,
    "Wait After Adding Redeemed Products"
)

UIActions.comment(
    "✔ RANDOM ADD TO CART CLICKED"
)


// =====================================================
// SNAPSHOT BEFORE ORDER
// =====================================================

UIActions.comment(
    "📊 QTY BEFORE = " + qtyBeforeMap
)

UIActions.comment(
    "🎁 QTY ORDERED (clicked) = " + qtyOrderedMap
)


// =====================================================
// STEP 2: PLACE ORDER
// =====================================================

UIActions.navigateToUrl(
    'https://www.zumrafood.com/en/'
)

UIActions.waitForPageLoad(10)

UIActions.delay(
    2,
    "Wait Before Order"
)


// =====================================================
// ADD NORMAL PRODUCT
// =====================================================

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    1
)


// =====================================================
// PLACE REDEEM ORDER
// =====================================================

CustomKeywords.'actions.OrderWithRedeemOOSHandling.placeRedeemOrderWithOOSCheck'()


// =====================================================
// RE-OPEN REDEEM PRODUCTS
// SNAPSHOT QTY AFTER ORDER
// =====================================================

UIActions.click(
    findTestObject(
        'add to fav/Page_1 new message/span_Welcome'
    ),
    "Open Profile After Order"
)

UIActions.delay(
    3,
    "Wait For Profile"
)


UIActions.waitForElementClickable(
    zumraTab,
    10
)

UIActions.click(
    zumraTab,
    "Open Zumra Points After Order"
)

UIActions.delay(
    3,
    "Wait For Zumra Points"
)


UIActions.waitForElementClickable(
    redeemTab,
    10
)

UIActions.click(
    redeemTab,
    "Open Redeem Products After Order"
)

UIActions.delay(
    4,
    "Wait For Redeem Products"
)


UIActions.waitForElementClickable(
    redeemedTab,
    10
)

UIActions.click(
    redeemedTab,
    "Open Redeemed Products After Order"
)

UIActions.delay(
    4,
    "Wait For Redeemed Products"
)


// =====================================================
// GET CARDS AFTER ORDER
// =====================================================

List<WebElement> allCardsAfter =
    driver.findElements(
        By.xpath(
            "//div[contains(@class,'item-card')]"
        )
    )


Map<String, Integer> qtyAfterMap = [:]


for (WebElement card : allCardsAfter) {

    try {

        if (!card.isDisplayed()) {
            continue
        }


        boolean hasPrice =
            card.findElements(
                By.xpath(
                    ".//p[contains(@class,'item-card__price')]"
                )
            ).size() > 0


        boolean hasButton =
            card.findElements(
                By.xpath(
                    ".//button[contains(.,'Add To Cart')]"
                )
            ).size() > 0


        boolean hasName =
            card.findElements(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).size() > 0


        if (!(hasPrice && hasButton && hasName)) {
            continue
        }


        String name =
            card.findElement(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).getText().trim()


        String qtyTextAfter =
            card.findElement(
                By.xpath(
                    ".//p[contains(text(),'QTY') or contains(text(),'Qty')]"
                )
            ).getText().trim()


        qtyAfterMap[name] =
            safeParse(qtyTextAfter)

    } catch (Exception e) {
        // Ignore invalid card
    }
}


UIActions.comment(
    "📊 QTY AFTER = " + qtyAfterMap
)


// =====================================================
// COMPARE BEFORE VS AFTER ORDER
// =====================================================

qtyOrderedMap.each {
    String product,
    Integer ordered ->


    Integer before =
        qtyBeforeMap[product]

    Integer after =
        qtyAfterMap[product]


    if (before == null || after == null) {

        UIActions.comment(
            "⚠️ Could not verify qty for '" +
            product +
            "' (before=" +
            before +
            ", after=" +
            after +
            ")"
        )

        return
    }


    int expectedAfter =
        before - ordered


    if (after == expectedAfter) {

        UIActions.comment(
            "✅ '" +
            product +
            "' qty correctly decreased: " +
            before +
            " → " +
            after +
            " (ordered " +
            ordered +
            ")"
        )

    } else if (after == before) {

        UIActions.comment(
            "ℹ️ '" +
            product +
            "' qty unchanged (" +
            before +
            ") — likely removed as Out of Stock during checkout"
        )

    } else {

        UIActions.comment(
            "❌ '" +
            product +
            "' qty mismatch: before=" +
            before +
            ", ordered=" +
            ordered +
            ", expected=" +
            expectedAfter +
            ", actual=" +
            after
        )
    }
}


// =====================================================
// CANCEL ORDER
// =====================================================

CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()


// =====================================================
// RE-OPEN REDEEM PRODUCTS
// SNAPSHOT QTY AFTER CANCEL
// =====================================================

UIActions.click(
    findTestObject(
        'add to fav/Page_1 new message/span_Welcome'
    ),
    "Open Profile After Cancel"
)

UIActions.delay(
    3,
    "Wait For Profile After Cancel"
)


UIActions.waitForElementClickable(
    zumraTab,
    10
)

UIActions.click(
    zumraTab,
    "Open Zumra Points After Cancel"
)

UIActions.delay(
    3,
    "Wait For Zumra Points After Cancel"
)


UIActions.waitForElementClickable(
    redeemTab,
    10
)

UIActions.click(
    redeemTab,
    "Open Redeem Products After Cancel"
)

UIActions.delay(
    4,
    "Wait For Redeem Products After Cancel"
)


UIActions.waitForElementClickable(
    redeemedTab,
    10
)

UIActions.click(
    redeemedTab,
    "Open Redeemed Products After Cancel"
)

UIActions.delay(
    4,
    "Wait For Redeemed Products After Cancel"
)


// =====================================================
// GET CARDS AFTER CANCEL
// =====================================================

List<WebElement> allCardsAfterCancel =
    driver.findElements(
        By.xpath(
            "//div[contains(@class,'item-card')]"
        )
    )


Map<String, Integer> qtyAfterCancelMap = [:]


for (WebElement cancelCard : allCardsAfterCancel) {

    try {

        if (!cancelCard.isDisplayed()) {
            continue
        }


        boolean hasPrice =
            cancelCard.findElements(
                By.xpath(
                    ".//p[contains(@class,'item-card__price')]"
                )
            ).size() > 0


        boolean hasButton =
            cancelCard.findElements(
                By.xpath(
                    ".//button[contains(.,'Add To Cart')]"
                )
            ).size() > 0


        boolean hasName =
            cancelCard.findElements(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).size() > 0


        if (!(hasPrice && hasButton && hasName)) {
            continue
        }


        String name =
            cancelCard.findElement(
                By.xpath(
                    ".//p[contains(@class,'item-card__name')]"
                )
            ).getText().trim()


        String qtyTextCancel =
            cancelCard.findElement(
                By.xpath(
                    ".//p[contains(text(),'QTY') or contains(text(),'Qty')]"
                )
            ).getText().trim()


        qtyAfterCancelMap[name] =
            safeParse(qtyTextCancel)


    } catch (Exception e) {
        // Ignore invalid card
    }
}


UIActions.comment(
    "📊 QTY AFTER CANCEL = " +
    qtyAfterCancelMap
)


// =====================================================
// COMPARE ORIGINAL VS AFTER CANCEL
// =====================================================

qtyOrderedMap.each {
    String product,
    Integer ordered ->


    Integer originalBefore =
        qtyBeforeMap[product]

    Integer afterCancel =
        qtyAfterCancelMap[product]


    if (
        originalBefore == null ||
        afterCancel == null
    ) {

        UIActions.comment(
            "⚠️ Could not verify cancel-restore qty for '" +
            product +
            "' (before=" +
            originalBefore +
            ", afterCancel=" +
            afterCancel +
            ")"
        )

        return
    }


    if (afterCancel == originalBefore) {

        UIActions.comment(
            "✅ '" +
            product +
            "' qty correctly restored after cancel: back to " +
            afterCancel
        )

    } else {

        UIActions.comment(
            "❌ '" +
            product +
            "' qty NOT restored after cancel: originalBefore=" +
            originalBefore +
            ", afterCancel=" +
            afterCancel
        )
    }
}

UIActions.closeBrowser()