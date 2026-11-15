
// ======================================================
// IMPORTS
// ======================================================
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "navigating between zumra pts tabs ",
	
		story: "navigating between zumra pts tabs",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)
// ======================================================
// OPEN APP + LOAD SESSION
// ======================================================
UIActions.openBrowser(
	'',
	"Open Browser"
)

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en/',
	"Open ZumraFood Website"
)

UIActions.loadCookies(
	"cookies.data",
	"Load Saved Cookies"
)

UIActions.refresh(
	"Refresh Page After Loading Cookies"
)

// ======================================================
// GO TO PROFILE
// ======================================================
UIActions.click(
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
	"Open Profile Menu"
)

UIActions.waitForPageLoad(
	10,
	"Wait For Account Page"
)

UIActions.delay(
	3,
	"Wait For Profile Page"
)

UIActions.verifyMatch(
	UIActions.getUrl(),
	".*my-account/details/account-details.*",
	true,
	"Verify Account Details URL"
)

// ======================================================
// ZUMRA TAB
// ======================================================
TestObject zumraTab = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//span[normalize-space()='Zumra Points']/ancestor::div[contains(@class,'profile-tabs__tab')]"
)

UIActions.click(
	zumraTab,
	"Open Zumra Points Tab"
)

UIActions.delay(
	2,
	"Wait For Zumra Points Tab"
)

// ======================================================
// REDEEM PRODUCTS MAIN TAB
// ======================================================
TestObject redeemProductsTab = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='tab' and normalize-space()='Redeem Products']"
)

UIActions.waitForElementClickable(
	redeemProductsTab,
	10,
	"Wait For Redeem Products Tab"
)

UIActions.click(
	redeemProductsTab,
	"Open Redeem Products Tab"
)

UIActions.delay(
	2,
	"Wait For Redeem Products"
)

// ======================================================
// REDEEMED PRODUCTS SUB TAB
// ======================================================
TestObject redeemedProducts = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//div[contains(@class,'v-btn-toggle')]//button[.//span[normalize-space()='Redeemed Products']])[last()]"
)

UIActions.waitForElementPresent(
	redeemedProducts,
	10,
	"Wait For Redeemed Products Button"
)

UIActions.waitForElementClickable(
	redeemedProducts,
	10,
	"Wait For Redeemed Products Button Clickable"
)

UIActions.click(
	redeemedProducts,
	"Open Redeemed Products"
)

// ======================================================
// COUPONS TAB
// ======================================================
TestObject couponsTab = new TestObject().addProperty(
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

UIActions.verifyElementAttributeValue(
	couponsTab,
	"aria-selected",
	"true",
	10,
	"Verify Coupons Tab Selected"
)

// ======================================================
// USED COUPONS
// ======================================================
TestObject usedCoupons = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//button[.//span[normalize-space()='Used']])[2]"
)

UIActions.waitForElementClickable(
	usedCoupons,
	10,
	"Wait For Used Coupons Button"
)

UIActions.click(
	usedCoupons,
	"Open Used Coupons"
)

// ======================================================
// SEND TO WALLET TAB
// ======================================================
TestObject walletTab = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='tab' and normalize-space()='Send to Wallet']"
)

UIActions.waitForElementClickable(
	walletTab,
	10,
	"Wait For Send To Wallet Tab"
)

UIActions.click(
	walletTab,
	"Open Send To Wallet Tab"
)

// ======================================================
// REDEEM HISTORY TAB
// ======================================================
TestObject redeemHistoryTab = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='tab' and normalize-space()='Redeem History']"
)

UIActions.waitForElementClickable(
	redeemHistoryTab,
	10,
	"Wait For Redeem History Tab"
)

UIActions.click(
	redeemHistoryTab,
	"Open Redeem History Tab"
)

// ======================================================
// GUIDE TAB
// ======================================================
TestObject guideTab = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='tab' and normalize-space()='Gain/Redeem Guide']"
)

UIActions.waitForElementClickable(
	guideTab,
	10,
	"Wait For Gain/Redeem Guide Tab"
)

UIActions.click(
	guideTab,
	"Open Gain/Redeem Guide Tab"
)

// ======================================================
// POINTS VALIDATION
// ======================================================
TestObject zumraPts = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//span[normalize-space()='Zumra Points']/following-sibling::span"
)

TestObject pendingPts = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//span[normalize-space()='Pending Points']/following-sibling::span"
)

String zumra = UIActions.getText(
	zumraPts,
	"Get Zumra Points"
)

String pending = UIActions.getText(
	pendingPts,
	"Get Pending Points"
)

UIActions.log(
	"Zumra Points: " + zumra,
	"Log Zumra Points"
)

UIActions.log(
	"Pending Points: " + pending,
	"Log Pending Points"
)

UIActions.verifyMatch(
	zumra,
	".*\\d+\\s*pts.*",
	true,
	"Verify Zumra Points Format"
)

UIActions.verifyMatch(
	pending,
	".*\\d+\\s*pts.*",
	true,
	"Verify Pending Points Format"
)

// ======================================================
// CLOSE BROWSER
// ======================================================
UIActions.closeBrowser(
	"Close Browser"
)

