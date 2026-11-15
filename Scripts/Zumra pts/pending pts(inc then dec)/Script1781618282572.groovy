
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "pending pts (inc then dec) ",
	
		story: "pending pts (inc then dec)",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


// =========================================
// HELPERS
// =========================================

def openProfile() {

	UIActions.click(
		findTestObject('add to fav/Page_1 new message/span_Welcome'),
		"Open Profile Menu"
	)

	UIActions.waitForPageLoad(
		10,
		"Wait For Profile Page"
	)

	UIActions.delay(
		3,
		"Wait For Profile Page"
	)

	UIActions.verifyMatch(
		UIActions.getUrl("Get Current URL"),
		".*my-account/details/account-details.*",
		true,
		"Verify Account Details URL"
	)
}


def getPendingPoints() {

	TestObject zumraTab = new TestObject('zumraTab')

	zumraTab.addProperty(
		'xpath',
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

	TestObject pendingPts = new TestObject('pendingPts')

	pendingPts.addProperty(
		'xpath',
		ConditionType.EQUALS,
		"//span[normalize-space()='Pending Points']/following-sibling::span"
	)

	String pointsText = UIActions.getText(
		pendingPts,
		"Get Pending Points"
	).trim()

	return pointsText.replaceAll('[^0-9]', '').toInteger()
}


// =========================================
// OPEN WEBSITE
// =========================================

UIActions.openBrowser(
	'',
	"Open Browser"
)

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en/',
	"Open ZumraFood Website"
)


// =========================================
// LOAD COOKIES
// =========================================

UIActions.loadCookies(
	"cookies.data",
	"Load Saved Cookies"
)

UIActions.comment(
	"Cookies loaded successfully",
	"Load Cookies"
)

UIActions.refresh(
	"Refresh Page After Loading Cookies"
)

UIActions.waitForPageLoad(
	10,
	"Wait For Home Page"
)


// =========================================
// GET PENDING POINTS BEFORE ORDER
// =========================================

openProfile()

int pendingBefore = getPendingPoints()

UIActions.log(
	"Pending Before Order = ${pendingBefore}",
	"Log Pending Points Before Order"
)


// =========================================
// CREATE ORDER
// =========================================

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en',
	"Navigate To ZumraFood Home Page"
)

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
	'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
	'Cart count/Page_1 new message/a_4',
	1
)

CustomKeywords.'actions.OrderActions.placeOrder'()

UIActions.delay(
	5,
	"Wait After Order Creation"
)


// =========================================
// VERIFY PENDING POINTS INCREASED
// =========================================

openProfile()

int pendingAfterOrder = getPendingPoints()

UIActions.log(
	"Pending After Order = ${pendingAfterOrder}",
	"Log Pending Points After Order"
)

assert pendingAfterOrder > pendingBefore :
	"Pending points did not increase after order creation. Before=${pendingBefore}, After=${pendingAfterOrder}"

UIActions.comment(
	"✓ Pending points increased after order creation",
	"Verify Pending Points Increased"
)


// =========================================
// CANCEL ORDER
// =========================================

CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

UIActions.delay(
	5,
	"Wait After Order Cancellation"
)


// =========================================
// VERIFY PENDING POINTS DECREASED
// =========================================

openProfile()

int pendingAfterCancel = getPendingPoints()

UIActions.log(
	"Pending After Cancel = ${pendingAfterCancel}",
	"Log Pending Points After Cancellation"
)

assert pendingAfterCancel < pendingAfterOrder :
	"Pending points did not decrease after cancellation. After Order=${pendingAfterOrder}, After Cancel=${pendingAfterCancel}"

assert pendingAfterCancel == pendingBefore :
	"Pending points did not return to original value. Before=${pendingBefore}, After Cancel=${pendingAfterCancel}"

UIActions.comment(
	"✓ Pending points decreased after cancellation",
	"Verify Pending Points Decreased"
)

UIActions.comment(
	"✓ Pending points returned to original value",
	"Verify Pending Points Restored"
)


// =========================================
// CLOSE BROWSER
// =========================================

UIActions.closeBrowser(
	"Close Browser"
)

