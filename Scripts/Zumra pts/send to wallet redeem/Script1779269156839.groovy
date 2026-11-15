import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import org.openqa.selenium.*
import java.util.Arrays

import framework.UIActions

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "send to wallet  ",
	
		story: "send to wallet",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


// ======================================================
// HELPERS
// ======================================================

TestObject makeTO(String xpath) {

TestObject to = new TestObject()

to.addProperty(
    "xpath",
    ConditionType.EQUALS,
    xpath
)

return to


}

// ======================================================
// PARSE POINTS
// Example: "500 Points" → 500
// ======================================================

int safeParse(String text) {

if (text == null || text.trim().isEmpty()) {
    return 0
}

String cleaned = text.replaceAll("[^0-9]", "")

return cleaned ? cleaned.toInteger() : 0

}

// ======================================================
// PARSE MONEY
// Example: "3120.00 EGP" → 3120.00
// Example: "25 EGP" → 25.00
// ======================================================

double safeParseAmount(String text) {

if (text == null || text.trim().isEmpty()) {
    return 0.0
}

String cleaned = text.replaceAll("[^0-9.]", "")

return cleaned ? cleaned.toDouble() : 0.0


}

// ======================================================
// OPEN APP
// ======================================================

UIActions.openBrowser(
'',
'Open Browser'
)

UIActions.navigateToUrl(
'https://www.zumrafood.com/en/',
'Navigate To Zumrafood'
)

// ======================================================
// LOAD COOKIES
// ======================================================

UIActions.loadCookies(
'cookies.data',
'Load Cookies'
)

UIActions.refresh(
'Refresh Page'
)

UIActions.comment(
'=================================================='
)

UIActions.comment(
'TEST STARTED: REDEEM POINTS TO WALLET'
)

UIActions.comment(
'=================================================='
)

// ======================================================
// OPEN PROFILE
// ======================================================

UIActions.click(
findTestObject(
'add to fav/Page_1 new message/span_Welcome'
),
'Open Profile'
)

UIActions.delay(
3,
'Wait For Profile'
)

// ======================================================
// ACCOUNT DETAILS TAB
// ======================================================

TestObject accountDetailsTab = makeTO(
"//div[contains(@class,'profile-tabs__tab') and " +
".//span[normalize-space()='Account Details']]"
)

UIActions.click(
accountDetailsTab,
'Open Account Details'
)

UIActions.delay(
3,
'Wait For Account Details'
)

// ======================================================
// WALLET BALANCE BEFORE REDEMPTION
// ======================================================
//
// Example:
//
// <strong>
//     3120.00
//     <span>EGP</span>
// </strong>
//
// ======================================================

TestObject walletBalanceObj = makeTO(
"//strong[span[normalize-space()='EGP']]"
)

UIActions.waitForElementPresent(
walletBalanceObj,
10,
'Wait For Wallet Balance'
)

String walletBalanceBeforeText =
UIActions.getText(
walletBalanceObj,
'Get Wallet Balance Before Redemption'
)

double walletBalanceBefore =
safeParseAmount(walletBalanceBeforeText)

UIActions.comment(
"WALLET BALANCE BEFORE REDEEM = " +
walletBalanceBefore +
" EGP"
)

// ======================================================
// OPEN ZUMRA POINTS
// ======================================================

TestObject zumraTab = makeTO(
"//span[normalize-space()='Zumra Points']" +
"/ancestor::div[contains(@class,'profile-tabs__tab')]"
)

UIActions.click(
zumraTab,
'Open Zumra Points'
)

UIActions.delay(
3,
'Wait For Zumra Points'
)

// ======================================================
// GET USER POINTS BEFORE REDEMPTION
// ======================================================

TestObject userPtsObj = makeTO(
"(//span[contains(text(),'Zumra Points')]/following-sibling::span)[2]"
)

String pointsBeforeText =
UIActions.getText(
userPtsObj,
'Get User Points Before Redemption'
)

int userPointsBefore =
safeParse(pointsBeforeText)

UIActions.comment(
"POINTS BEFORE REDEEM = " +
userPointsBefore
)

// ======================================================
// OPEN SEND TO WALLET TAB
// ======================================================

TestObject walletTab = makeTO(
"//div[@role='tab' and normalize-space()='Send to Wallet']"
)

UIActions.click(
walletTab,
'Open Send To Wallet Tab'
)

UIActions.delay(
3,
'Wait For Send To Wallet Tab'
)

// ======================================================
// FIND REDEEM CARDS
// ======================================================

List<WebElement> cards =
UIActions.findWebElements(
makeTO(
"//div[contains(@class,'v-window-item--active')]" +
"//div[contains(@class,'v-list-item')]"
),
10
)

WebElement targetBtn = null
WebElement targetCard = null

int redeemPts = 0
double redeemAmount = 0.0

// ======================================================
// FIND FIRST AFFORDABLE REDEEM OPTION
// ======================================================

for (WebElement card : cards) {


try {

    // ==================================================
    // FIND REDEEM BUTTON
    // ==================================================

    WebElement btn =
        card.findElement(
            By.xpath(
                ".//button[.//span[normalize-space()='Redeem']]"
            )
        )

    if (!btn.isDisplayed()) {
        continue
    }


    // ==================================================
    // CHECK BUTTON IS NOT DISABLED
    // ==================================================

    String cls =
        btn.getAttribute("class")

    if (
        cls != null &&
        cls.contains("v-btn--disabled")
    ) {
        continue
    }


    // ==================================================
    // GET REQUIRED POINTS
    // ==================================================

    String ptsText =
        card.findElement(
            By.xpath(
                ".//div[contains(@class,'v-list-item__subtitle')]"
            )
        ).getText()

    int pts =
        safeParse(ptsText)


    UIActions.comment(
        "CARD POINTS = " + pts
    )


    // ==================================================
    // SELECT FIRST AFFORDABLE CARD
    // ==================================================

    if (
        pts > 0 &&
        userPointsBefore >= pts
    ) {

        targetBtn = btn
        targetCard = card
        redeemPts = pts

        break
    }

} catch (Exception e) {

    UIActions.comment(
        "SKIP CARD"
    )
}


}

// ======================================================
// VALIDATE REDEEM OPTION
// ======================================================

if (
targetCard == null ||
targetBtn == null
) {


UIActions.comment(
    "❌ NO AFFORDABLE WALLET REDEEM OPTION FOUND"
)

UIActions.closeBrowser(
    'Close Browser'
)

return

}

UIActions.comment(
"SELECTED REDEEM POINTS = " +
redeemPts
)

// ======================================================
// GET REDEEM EGP AMOUNT
// ======================================================
//
// Example card:
//
// <div class="v-list-item__title">
//     25
//     <span>EGP</span>
// </div>
//
// Result:
// "25 EGP"
// → 25.00
//
// ======================================================

try {


WebElement amountElement =
    targetCard.findElement(
        By.xpath(
            ".//div[contains(@class,'v-list-item__title')" +
            " and .//span[normalize-space()='EGP']]"
        )
    )


String redeemAmountText =
    amountElement.getText()


redeemAmount =
    safeParseAmount(
        redeemAmountText
    )


UIActions.comment(
    "REDEEM AMOUNT = " +
    redeemAmount +
    " EGP"
)


} catch (Exception e) {


UIActions.comment(
    "❌ Could not find EGP redeem amount inside selected card"
)

throw new Exception(
    "Redeem amount could not be identified inside selected card."
)


}

// ======================================================
// VALIDATE REDEEM AMOUNT
// ======================================================

if (redeemAmount <= 0) {


throw new Exception(
    "Invalid redeem amount: " +
    redeemAmount
)


}

// ======================================================
// CALCULATE EXPECTED VALUES
// ======================================================

// Points should decrease by redeemed points.
int expectedPointsAfter =
userPointsBefore - redeemPts

// Wallet should increase by redeemed EGP amount.
double expectedWalletBalance =
walletBalanceBefore + redeemAmount

UIActions.comment(
"EXPECTED POINTS AFTER REDEEM = " +
expectedPointsAfter
)

UIActions.comment(
"EXPECTED WALLET BALANCE AFTER REDEEM = " +
expectedWalletBalance +
" EGP"
)

// ======================================================
// CLICK REDEEM
// ======================================================

UIActions.executeJavaScript(
"arguments[0].scrollIntoView({block:'center'});",
Arrays.asList(targetBtn),
'Scroll To Redeem Button'
)

UIActions.delay(
1,
'Wait Before Redeem'
)

UIActions.executeJavaScript(
"arguments[0].click();",
Arrays.asList(targetBtn),
'Click Redeem Button'
)

UIActions.comment(
'✓ REDEEM CLICKED'
)

// ======================================================
// CONFIRM REDEMPTION
// ======================================================

TestObject confirmBtn = makeTO(
"//button[.//span[normalize-space()='Confirm']]"
)

UIActions.waitForElementClickable(
confirmBtn,
10,
'Wait For Confirm Button'
)

UIActions.click(
confirmBtn,
'Confirm Redemption'
)

UIActions.delay(
5,
'Wait After Redemption'
)

// ======================================================
// VERIFY POINTS AFTER REDEMPTION
// ======================================================

int pointsAfter =
safeParse(
UIActions.getText(
userPtsObj,
'Get Points After Redemption'
)
)

UIActions.comment(
"POINTS AFTER REDEEM = " +
pointsAfter
)

// ======================================================
// VERIFY POINTS DECREASED
// ======================================================

UIActions.verifyEqual(
pointsAfter,
expectedPointsAfter,
'Verify Points Decreased After Redemption'
)

// ======================================================
// OPEN ACCOUNT DETAILS AGAIN
// ======================================================

UIActions.click(
accountDetailsTab,
'Open Account Details After Redemption'
)

UIActions.delay(
3,
'Wait For Account Details Update'
)

// ======================================================
// GET WALLET BALANCE AFTER REDEMPTION
// ======================================================

UIActions.waitForElementPresent(
walletBalanceObj,
10,
'Wait For Updated Wallet Balance'
)

String walletBalanceAfterText =
UIActions.getText(
walletBalanceObj,
'Get Wallet Balance After Redemption'
)

double walletBalanceAfter =
safeParseAmount(
walletBalanceAfterText
)

UIActions.comment(
"WALLET BALANCE AFTER REDEEM = " +
walletBalanceAfter +
" EGP"
)

// ======================================================
// VERIFY WALLET BALANCE
// ======================================================
//
// Wallet After =
// Wallet Before + Redeemed EGP Amount
//
// Example:
// 3120 + 25 = 3145 EGP
//
// ======================================================

UIActions.verifyEqual(
walletBalanceAfter,
expectedWalletBalance,
'Verify Wallet Balance Increased After Redemption'
)

// ======================================================
// ADDITIONAL EXPLICIT VALIDATIONS
// ======================================================

if (pointsAfter != userPointsBefore - redeemPts) {

throw new AssertionError(
    "Points validation failed. " +
    "Expected: " +
    (userPointsBefore - redeemPts) +
    ", Actual: " +
    pointsAfter
)


}

if (walletBalanceAfter != walletBalanceBefore + redeemAmount) {


throw new AssertionError(
    "Wallet balance validation failed. " +
    "Expected: " +
    (walletBalanceBefore + redeemAmount) +
    ", Actual: " +
    walletBalanceAfter
)


}

// ======================================================
// FINAL TEST RESULT
// ======================================================

UIActions.comment(
'=================================================='
)

UIActions.comment(
'✓ REDEEM WALLET TEST PASSED'
)

UIActions.comment(
'--------------------------------------------------'
)

UIActions.comment(
"Points Before   = " +
userPointsBefore
)

UIActions.comment(
"Redeemed Points = " +
redeemPts
)

UIActions.comment(
"Points After    = " +
pointsAfter
)

UIActions.comment(
'--------------------------------------------------'
)

UIActions.comment(
"Wallet Before = " +
walletBalanceBefore +
" EGP"
)

UIActions.comment(
"Redeem Amount = " +
redeemAmount +
" EGP"
)

UIActions.comment(
"Wallet After  = " +
walletBalanceAfter +
" EGP"
)

UIActions.comment(
'--------------------------------------------------'
)

UIActions.comment(
"Expected Wallet After = " +
expectedWalletBalance +
" EGP"
)

UIActions.comment(
'=================================================='
)

UIActions.comment(
'TEST COMPLETED SUCCESSFULLY'
)

UIActions.comment(
'=================================================='
)

UIActions.closeBrowser(
	"Close Browser"
)
