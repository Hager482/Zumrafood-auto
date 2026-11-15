
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject

import org.openqa.selenium.WebElement
import org.openqa.selenium.By

/**
 * TEST CASE: Redeem Voucher and Verify in Coupons > Available
 *
 * Flow:
 * 1. Open Zumra Points
 * 2. Check user points vs voucher redemption points
 * 3. If insufficient points -> Fail
 * 4. If sufficient points -> Redeem
 * 5. Verify voucher in Coupons > Available
 */
import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "redeeem coupon  voucher ",
	
		story: "redeeem coupon  voucher",
	
		priority: "med",
	
		severity: "med",
	
	
	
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
// SETUP
// =====================================================
UIActions.openBrowser(
	'',
	"Open Browser"
)

UIActions.maximizeWindow(
	"Maximize Window"
)

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en/',
	"Open ZumraFood Website"
)

UIActions.waitForPageLoad(
	10,
	"Wait For ZumraFood Page"
)


// =====================================================
// LOAD COOKIES
// =====================================================
UIActions.loadCookies(
	"cookies.data",
	"Load Authentication Cookies"
)

UIActions.refresh(
	"Refresh Page After Loading Cookies"
)


// =====================================================
// TEST START
// =====================================================
UIActions.comment(
	"======================================================================",
	"Test Start"
)

UIActions.comment(
	"TEST: Redeem Voucher - Check Points and Move to Coupons Available",
	"Test Start"
)

UIActions.comment(
	"======================================================================",
	"Test Start"
)


// =====================================================
// NAVIGATE TO PROFILE
// =====================================================
UIActions.click(
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
	"Open User Profile"
)

UIActions.delay(
	3,
	"Wait For User Profile"
)

UIActions.comment(
	"✓ Opened User Profile",
	"Profile Navigation"
)


// =====================================================
// OPEN ZUMRA POINTS
// DEFAULT = REDEEM VOUCHERS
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

UIActions.click(
	zumraTab,
	"Open Zumra Points Tab"
)

UIActions.delay(
	3,
	"Wait For Zumra Points Content"
)

UIActions.comment(
	"✓ Opened Zumra Points Tab (Default = Redeem Vouchers)",
	"Zumra Points Navigation"
)


// =====================================================
// GET USER POINTS
// =====================================================
TestObject userPtsObj = new TestObject()

userPtsObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//span[contains(text(),'Zumra Points')]/following-sibling::span)[2]"
)

String userPointsText = UIActions.getText(
	userPtsObj,
	"Get User Points"
)

int userPoints = safeParse(userPointsText)

UIActions.comment(
	"USER POINTS = " + userPoints,
	"User Points"
)


// =====================================================
// WAIT FOR VOUCHERS TO LOAD
// =====================================================
TestObject activePanel = new TestObject()

activePanel.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[contains(@class,'v-window-item--active')]"
)

UIActions.waitForElementVisible(
	activePanel,
	10,
	"Wait For Active Voucher Panel"
)


// =====================================================
// GET FIRST AVAILABLE VOUCHER
// =====================================================
TestObject vouchersObj = new TestObject()

vouchersObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[contains(@class,'v-window-item--active')]//div[contains(@class,'v-list-item')]"
)

List<WebElement> vouchers =
	UIActions.findWebElements(
		vouchersObj,
		10
	)

UIActions.comment(
		"AVAILABLE VOUCHERS = " + vouchers.size(),
		"Available Vouchers"
)


// =====================================================
// NO VOUCHERS
// =====================================================
if (vouchers.isEmpty()) {

	UIActions.comment(
		"ERROR: No vouchers available",
		"No Vouchers"
	)

	UIActions.closeBrowser(
		"Close Browser"
	)

	return
}


// =====================================================
// GET FIRST VOUCHER DETAILS
// =====================================================
WebElement firstVoucher = vouchers.get(0)

String voucherName = ""

int requiredPoints = 0

WebElement redeemBtn = null


// =====================================================
// GET VOUCHER NAME
// =====================================================
try {

	List<WebElement> nameElements =
		firstVoucher.findElements(
			By.xpath(
				".//p[contains(@class,'item-card__name')] | " +
				".//div[contains(@class,'v-list-item__title')]"
			)
		)

	if (nameElements.size() >= 2) {

		voucherName =
			nameElements.get(1).getText().trim()

	} else if (nameElements.size() == 1) {

		voucherName =
			nameElements.get(0).getText().trim()
	}

} catch (Exception e) {

	voucherName =
		firstVoucher.getText().trim()
}


// =====================================================
// GET REQUIRED POINTS
// =====================================================
try {

	String ptsText =
		firstVoucher.findElement(
			By.xpath(
				".//div[contains(@class,'v-list-item__subtitle')]"
			)
		).getText()

	requiredPoints = safeParse(ptsText)

} catch (Exception e) {

	UIActions.comment(
		"WARN: Could not extract voucher points",
		"Voucher Points Warning"
	)
}


// =====================================================
// GET REDEEM BUTTON
// =====================================================
try {

	redeemBtn =
		firstVoucher.findElement(
			By.xpath(
				".//button[.//span[normalize-space()='Redeem']]"
			)
		)

} catch (Exception e) {

	UIActions.comment(
		"ERROR: Redeem button not found",
		"Redeem Button Error"
	)

	UIActions.closeBrowser(
		"Close Browser"
	)

	return
}


UIActions.comment(
	"VOUCHER NAME = " + voucherName,
	"Voucher Details"
)

UIActions.comment(
	"REQUIRED POINTS = " + requiredPoints,
	"Voucher Details"
)


// =====================================================
// CHECK SUFFICIENT POINTS
// =====================================================
if (userPoints < requiredPoints) {

	UIActions.comment(
		"ERROR: Insufficient Points!",
		"Insufficient Points"
	)

	UIActions.comment(
		"USER POINTS: " + userPoints +
		" < REQUIRED: " + requiredPoints,
		"Insufficient Points"
	)

	assert false :
		"FAIL: User has insufficient points to redeem this voucher"

	UIActions.closeBrowser(
		"Close Browser"
	)

	return
}


UIActions.comment(
	"✓ User has sufficient points to redeem",
	"Points Validation"
)


// =====================================================
// SCROLL TO REDEEM BUTTON
// =====================================================
UIActions.executeJavaScript(
	"arguments[0].scrollIntoView({block:'center'});",
	[redeemBtn],
	"Scroll To Redeem Button"
)

UIActions.delay(
	1,
	"Wait Before Redeeming"
)


// =====================================================
// CLICK REDEEM BUTTON
// =====================================================
try {

	redeemBtn.click()

} catch (Exception e) {

	UIActions.executeJavaScript(
		"arguments[0].click();",
		[redeemBtn],
		"JavaScript Click Redeem Button"
	)
}

UIActions.comment(
	"✓ REDEEM BUTTON CLICKED",
	"Redeem Voucher"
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
	"Confirm Voucher Redemption"
)

UIActions.delay(
	5,
	"Wait After Voucher Redemption"
)

UIActions.comment(
	"✓ VOUCHER REDEEMED AND CONFIRMED",
	"Voucher Redemption"
)


// =====================================================
// CLICK COUPONS TAB
// =====================================================
TestObject couponsTab = new TestObject()

couponsTab.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='tab' and normalize-space()='Coupons']"
)

UIActions.waitForElementClickable(
	couponsTab,
	10,
	"Wait For Coupons Tab"
)

UIActions.click(
	couponsTab,
	"Open Coupons Tab"
)

UIActions.delay(
	3,
	"Wait For Coupons"
)

UIActions.comment(
	"✓ Navigated to Coupons Tab (Default = Available)",
	"Coupons Navigation"
)


// =====================================================
// VERIFY VOUCHER IN AVAILABLE COUPONS
// =====================================================
// Selenium is used here because we need to inspect
// multiple dynamic coupon WebElements.
def driver = com.kms.katalon.core.webui.driver.DriverFactory.getWebDriver()

List<WebElement> coupons =
	driver.findElements(
		By.xpath(
			"//div[contains(@class,'v-window-item--active')]//div[contains(@class,'coupon')] | " +
			"//div[contains(@class,'v-window-item--active')]//div[contains(@class,'card')]"
		)
	)

UIActions.comment(
		"COUPONS FOUND = " + coupons.size(),
		"Available Coupons"
)


boolean voucherFound = false


for (WebElement coupon : coupons) {

	String couponText = ""

	try {

		couponText =
			coupon.getText().toLowerCase()

	} catch (Exception e) {

		try {

			couponText =
				coupon.getAttribute("textContent").toLowerCase()

		} catch (Exception e2) {

			continue
		}
	}


	String normalizedVoucher =
		voucherName
			.toLowerCase()
			.replaceAll("[^a-z0-9 ]", " ")
			.replaceAll("\\s+", " ")
			.trim()


	String normalizedCoupon =
		couponText
			.replaceAll("[^a-z0-9 ]", " ")
			.replaceAll("\\s+", " ")
			.trim()


	String searchText =
		normalizedVoucher.substring(
			0,
			Math.min(8, normalizedVoucher.length())
		)


	if (
		normalizedCoupon.contains(searchText)
	) {

		voucherFound = true

		break
	}
}


// =====================================================
// FINAL ASSERTION
// =====================================================
assert voucherFound :
	"FAIL: Voucher '" +
	voucherName +
	"' NOT found in Coupons > Available"


UIActions.comment(
	"======================================================================",
	"Test Result"
)

UIActions.comment(
	"✓ TEST PASSED: Voucher Successfully Redeemed and in Coupons Available",
	"Test Result"
)

UIActions.comment(
	"======================================================================",
	"Test Result"
)


// =====================================================
// CLOSE BROWSER
// =====================================================
UIActions.closeBrowser(
	"Close Browser"
)

