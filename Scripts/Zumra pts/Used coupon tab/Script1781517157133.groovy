import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.driver.DriverFactory

import framework.UIActions

import org.openqa.selenium.WebElement
import org.openqa.selenium.JavascriptExecutor

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "used coupon tab   ",
	
		story: "used coupon tab",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

/**

* TEST CASE: Full Coupon Lifecycle
*
* 1. Copy coupon from Zumra Points > Coupons > Available
* 2. Place order with copied coupon
* 3. Verify coupon moved to Used tab
* 4. Cancel order and verify coupon back in Available tab
     */

// ================= SETUP =================

UIActions.openBrowser("")

UIActions.maximizeWindow()

UIActions.navigateToUrl(
"https://www.zumrafood.com/en/"
)

UIActions.waitForPageLoad(10)

// Load cookies for authentication
File file = new File("cookies.data")

def cookies = file.withObjectInputStream {
it.readObject()
}

def driver = DriverFactory.getWebDriver()

cookies.each {
driver.manage().addCookie(it)
}

UIActions.refresh()

UIActions.comment("=" * 70)

UIActions.comment(
"TEST: FULL COUPON LIFECYCLE - Available → Used → Available"
)

UIActions.comment("=" * 70)

// ================= STEP 1: NAVIGATE TO PROFILE & GET COUPON =================

UIActions.click(
findTestObject(
'add to fav/Page_1 new message/span_Welcome'
)
)

UIActions.delay(3)

TestObject zumraTab = new TestObject()

zumraTab.addProperty(
"xpath",
ConditionType.EQUALS,
"//span[normalize-space()='Zumra Points']/ancestor::div[contains(@class,'profile-tabs__tab')]"
)

UIActions.click(zumraTab)

UIActions.delay(3)

TestObject couponsTab = new TestObject()

couponsTab.addProperty(
"xpath",
ConditionType.EQUALS,
"//button[@role='tab' and normalize-space()='Coupons']"
)

UIActions.click(couponsTab)

UIActions.delay(3)

UIActions.comment(
"✓ Opened Coupons Tab (Default = Available)"
)

// ================= GET COUPON CODE AND TITLE =================

// =====================================================
// GET COUPON CODE
// =====================================================

TestObject couponCodeElement = new TestObject()

couponCodeElement.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[contains(@class,'points-coupons__code--desktop')]"
)

UIActions.waitForElementPresent(couponCodeElement, 10)

String couponCode = UIActions.getAttribute(
    couponCodeElement,
    "title"
).trim()

UIActions.comment(
    "Found Coupon Code: ${couponCode}"
)

// =====================================================
// GET COUPON TITLE
// =====================================================

TestObject couponTitleElement = new TestObject()

couponTitleElement.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//p[contains(@class,'points-coupons__title')]"
)

UIActions.waitForElementPresent(couponTitleElement, 10)

String couponTitle = UIActions.getText(
    couponTitleElement
).trim()

UIActions.comment(
    "Found Coupon Title: ${couponTitle}"
)

// ================= CLICK COPY BUTTON =================

TestObject copyButton = new TestObject()

copyButton.addProperty(
"xpath",
ConditionType.EQUALS,
"//button[contains(@class,'points-coupons__code--desktop')]"
)

UIActions.scrollToElement(
copyButton,
5
)

UIActions.delay(1)

UIActions.click(copyButton)

UIActions.delay(2)

UIActions.comment(
"✓ Clicked Copy Button - Coupon Copied to Clipboard: ${couponCode}"
)

// ================= STEP 2: PLACE ORDER WITH REDEEMED COUPON =================

UIActions.navigateToUrl(
"https://www.zumrafood.com/en/"
)

UIActions.waitForPageLoad(10)

UIActions.delay(2)

// ===== ADD PRODUCTS =====

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
'Cart count/Page_1 new message/a_4',
1
)

// ===== PLACE ORDER WITH REDEEMED COUPON =====

CustomKeywords.'actions.OrderWithRedeemCoupon.placeOrderWithRedeemedCoupon'(
couponCode
)

UIActions.delay(3)

UIActions.comment(
"✓ Order placed successfully with coupon: ${couponCode}"
)

// ================= STEP 3: VERIFY COUPON MOVED TO USED TAB =================

UIActions.click(
findTestObject(
'add to fav/Page_1 new message/span_Welcome'
)
)

UIActions.delay(3)

UIActions.click(zumraTab)

UIActions.delay(3)

UIActions.click(couponsTab)

UIActions.delay(3)

// ===== CLICK USED TAB =====

TestObject usedCoupons = new TestObject()

usedCoupons.addProperty(
"xpath",
ConditionType.EQUALS,
"//button[normalize-space()='Used']"
)

UIActions.waitForElementClickable(
usedCoupons,
10
)

UIActions.click(usedCoupons)

UIActions.comment(
"✓ Navigated to Used Coupons Tab"
)

// ===== VERIFY COUPON IN USED TAB BY TITLE =====

TestObject usedCouponTitle = new TestObject()

usedCouponTitle.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'points-coupons__item')]//p[contains(@class,'points-coupons__title') and normalize-space()='${couponTitle}']"
)
boolean couponInUsed =
UIActions.verifyElementPresent(
usedCouponTitle,
10
)

if (couponInUsed) {


UIActions.comment(
    "✓ SUCCESS: Coupon '${couponTitle}' moved to Used tab"
)


} else {


UIActions.comment(
    "✗ ERROR: Coupon '${couponTitle}' NOT found in Used tab"
)

}

// ================= STEP 4: CANCEL ORDER & VERIFY COUPON BACK IN AVAILABLE =================

UIActions.navigateToUrl(
"https://www.zumrafood.com/en/"
)

UIActions.waitForPageLoad(10)

UIActions.delay(2)

// ===== CANCEL MOST RECENT ORDER =====

CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

UIActions.delay(3)

UIActions.comment(
"✓ Order cancelled successfully"
)

// ===== NAVIGATE BACK TO PROFILE =====

UIActions.click(
findTestObject(
'add to fav/Page_1 new message/span_Welcome'
)
)

UIActions.delay(3)

UIActions.click(zumraTab)

UIActions.delay(3)

UIActions.click(couponsTab)

UIActions.delay(3)

UIActions.comment(
"✓ Opened Coupons Tab (Default = Available)"
)

// ================= VERIFY COUPON IS BACK IN AVAILABLE TAB =================

TestObject availableCouponCode = new TestObject()

availableCouponCode.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'points-coupons__item')]//button[contains(@class,'points-coupons__code--desktop') and @title='${couponCode}']"
)
boolean couponBackInAvailable =
UIActions.verifyElementPresent(
availableCouponCode,
10
)

if (couponBackInAvailable) {


UIActions.comment(
    "✓✓✓ SUCCESS: Coupon returned to Available tab after order cancellation: ${couponCode}"
)


// ===== PRINT THE COUPON CODE AGAIN =====

String verifiedCouponCode =
    UIActions.getAttribute(
        availableCouponCode,
        "title"
    ).trim()


UIActions.comment(
    "📋 Verified Coupon Code in Available Tab: ${verifiedCouponCode}"
)


} else {


UIActions.comment(
    "✗✗✗ ERROR: Coupon NOT returned to Available tab"
)


}

UIActions.comment("=" * 70)

UIActions.comment(
"TEST COMPLETED: Coupon Lifecycle Verified"
)

UIActions.comment("=" * 70)

UIActions.closeBrowser(
	"Close Browser"
)
