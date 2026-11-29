
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import framework.ReportMetadata

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject

import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

import com.kms.katalon.core.webui.driver.DriverFactory


ReportMetadata.set(
    module: "zumra pts",
    feature: "redeemed products tab",
    story: "redeemed products tab",
    priority: "med",
    severity: "med"
)


// =====================================================
// SAFE PARSER
// =====================================================

int safeParse(String text) {

    if (text == null) {
        return 0
    }

    String cleaned = text.replaceAll("[^0-9]", "")

    return cleaned ? cleaned.toInteger() : 0
}


// =====================================================
// OPEN APP
// =====================================================

UIActions.openBrowser('', "Open Browser")

UIActions.navigateToUrl(
    'https://www.zumrafood.com/en/',
    "Open ZumraFood Website"
)

UIActions.waitForPageLoad(10, "Wait For ZumraFood Page")


// =====================================================
// COOKIES
// =====================================================

UIActions.loadCookies(
    "cookies.data",
    "Load Authentication Cookies"
)

UIActions.refresh("Refresh Page After Loading Cookies")

UIActions.comment("TEST STARTED", "Test Start")


// =====================================================
// PROFILE
// =====================================================

UIActions.click(
    findTestObject('add to fav/Page_1 new message/span_Welcome'),
    "Open User Profile"
)

UIActions.delay(3, "Wait For User Profile")


// =====================================================
// ZUMRA POINTS TAB
// =====================================================

TestObject zumraTab = new TestObject()

zumraTab.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[normalize-space()='Zumra Points']/ancestor::div[contains(@class,'profile-tabs__tab')]"
)

UIActions.waitForElementClickable(
    zumraTab,
    10,
    "Wait For Zumra Points Tab"
)

UIActions.click(zumraTab, "Open Zumra Points Tab")

UIActions.delay(3, "Wait For Zumra Points")


// =====================================================
// USER POINTS
// =====================================================

TestObject userPtsObj = new TestObject()

userPtsObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[contains(@class,'points-page__balance-value')]"
)

int userPoints = safeParse(
    UIActions.getText(
        userPtsObj,
        "Get User Points"
    )
)

UIActions.comment(
    "USER POINTS = " + userPoints,
    "User Points"
)


// =====================================================
// OPEN REDEEM PRODUCTS TAB
// =====================================================

TestObject redeemTab = new TestObject()

redeemTab.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[@role='tab' and normalize-space()='Redeem Products']"
)

UIActions.waitForElementClickable(
    redeemTab,
    10,
    "Wait For Redeem Products Tab"
)

UIActions.click(redeemTab, "Open Redeem Products Tab")

UIActions.delay(4, "Wait For Redeem Products")


// =====================================================
// FIND PRODUCT CARDS
// =====================================================

TestObject cardsObj = new TestObject()

cardsObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'points-products__item')]"
)

List<WebElement> cards = UIActions.findWebElements(
    cardsObj,
    10
)

UIActions.comment(
    "PRODUCT CARDS FOUND = " + cards.size(),
    "Redeem Product Cards"
)


WebElement targetBtn = null
WebElement targetCard = null

int redeemPts = 0


// =====================================================
// FIND BEST REDEEMABLE PRODUCT
// =====================================================

for (WebElement card : cards) {

    try {

        // Find Redeem button INSIDE this card
        WebElement btn = card.findElement(
            By.xpath(
                ".//button[contains(@class,'points-products__action') and .//span[normalize-space()='Redeem']]"
            )
        )

        if (!btn.isDisplayed() || !btn.isEnabled()) {
            continue
        }

        if (btn.getAttribute("disabled") != null) {
            continue
        }

        // Get product points INSIDE this card
        String ptsText = card.findElement(
            By.xpath(
                ".//p[contains(@class,'points-products__points')]"
            )
        ).getText()

        int pts = safeParse(ptsText)

        UIActions.comment(
            "PRODUCT POINTS = " + pts,
            "Check Product Points"
        )

        // Select the most expensive product the user can afford
        if (pts > 0 && userPoints >= pts) {

            if (targetBtn == null || pts > redeemPts) {

                targetBtn = btn
                targetCard = card
                redeemPts = pts
            }
        }

    } catch (Exception e) {

        UIActions.comment(
            "SKIP CARD: " + e.getMessage(),
            "Skip Invalid Product Card"
        )
    }
}


// =====================================================
// NO REDEEMABLE PRODUCT
// =====================================================

if (targetBtn == null) {

    UIActions.comment(
        "NO REDEEMABLE PRODUCT FOUND",
        "No Redeemable Product"
    )

    UIActions.closeBrowser("Close Browser")

    return
}


UIActions.comment(
    "SELECTED POINTS = " + redeemPts,
    "Selected Product Points"
)


// =====================================================
// GET PRODUCT NAME
// =====================================================

String productName = ""

try {

    productName = targetCard.findElement(
        By.xpath(
            ".//p[contains(@class,'points-products__title')]"
        )
    ).getText().trim()

} catch (Exception e) {

    productName = targetCard.getText().trim()
}


UIActions.comment(
    "SELECTED PRODUCT = " + productName,
    "Selected Product"
)


// =====================================================
// GET POINTS BEFORE REDEMPTION
// =====================================================

int beforePts = safeParse(
    UIActions.getText(
        userPtsObj,
        "Get Points Before Redemption"
    )
)

UIActions.comment(
    "POINTS BEFORE = " + beforePts,
    "Points Before Redemption"
)


// =====================================================
// SCROLL TO REDEEM BUTTON
// =====================================================

UIActions.executeJavaScript(
    "arguments[0].scrollIntoView({block:'center'});",
    [targetBtn],
    "Scroll To Redeem Button"
)

UIActions.delay(1, "Wait Before Redeem")


// =====================================================
// CLICK REDEEM
// =====================================================

try {

    targetBtn.click()

} catch (Exception e) {

    UIActions.executeJavaScript(
        "arguments[0].click();",
        [targetBtn],
        "JavaScript Click Redeem Button"
    )
}

UIActions.comment(
    "REDEEM CLICKED",
    "Redeem Product"
)


// =====================================================
// CONFIRM REDEMPTION
// =====================================================

TestObject confirmBtn = new TestObject()

confirmBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[.//span[contains(normalize-space(),'Confirm')]]"
)

UIActions.waitForElementClickable(
    confirmBtn,
    15,
    "Wait For Confirm Button"
)

UIActions.click(
    confirmBtn,
    "Confirm Product Redemption"
)

UIActions.delay(5, "Wait After Redemption")


// =====================================================
// GET POINTS AFTER REDEMPTION
// =====================================================

int afterPts = safeParse(
    UIActions.getText(
        userPtsObj,
        "Get Points After Redemption"
    )
)

UIActions.comment(
    "POINTS BEFORE = " + beforePts,
    "Points Validation"
)

UIActions.comment(
    "POINTS AFTER = " + afterPts,
    "Points Validation"
)


// =====================================================
// VERIFY POINTS DEDUCTION
// =====================================================

UIActions.verifyEqual(
    afterPts,
    beforePts - redeemPts,
    "Verify Points Deducted After Redemption"
)


// =====================================================
// OPEN REDEEMED PRODUCTS TAB
// =====================================================

TestObject redeemedTab = new TestObject()

redeemedTab.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[contains(@class,'points-status-toggle__btn') and normalize-space()='Redeemed Products']"
)

UIActions.waitForElementClickable(
    redeemedTab,
    10,
    "Wait For Redeemed Products Tab"
)

UIActions.click(
    redeemedTab,
    "Open Redeemed Products Tab"
)

UIActions.delay(4, "Wait For Redeemed Products")


// =====================================================
// VERIFY REDEEMED PRODUCT
// =====================================================

WebDriver driver = DriverFactory.getWebDriver()

List<WebElement> productCards = driver.findElements(
    By.xpath("//div[contains(@class,'item-card') and contains(@class,'d-flex') and contains(@class,'flex-column')]")
)

boolean found = false
String matched = ""

String expectedKey = productName.toLowerCase()
    .replaceAll("[^a-z0-9 ]", " ")
    .replaceAll("\\s+", " ")
    .trim()

for (WebElement card : productCards) {
    try {
        WebElement nameElement = card.findElement(
            By.xpath(".//p[contains(@class,'item-card__name')][not(contains(text(),'QTY:'))]")
        )

        String actualName = nameElement.getText().trim()

        String actualKey = actualName.toLowerCase()
            .replaceAll("[^a-z0-9 ]", " ")
            .replaceAll("\\s+", " ")
            .trim()

        if (actualKey.contains(expectedKey) ||
            expectedKey.contains(actualKey)) {

            found = true
            matched = actualName
            break
        }

    } catch (Exception e) {
        continue
    }
}

assert found :
    "FAIL: Redeemed product not found: " + productName

UIActions.comment(
    "PASS: Redeemed product found: " + matched,
    "Redeemed Product Verification"
)

// =====================================================
// FINAL ASSERTION
// =====================================================

assert found :
    "Redeemed product NOT found: " + productName

UIActions.comment(
    "MATCHED PRODUCT = " + matched,
    "Redeemed Product Verification"
)

UIActions.comment(
    "REDEEMED PRODUCT VERIFIED SUCCESSFULLY",
    "Test Result"
)

UIActions.closeBrowser("Close Browser")
