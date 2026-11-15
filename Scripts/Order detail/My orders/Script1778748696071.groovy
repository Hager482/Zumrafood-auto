import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "order details module  ",
	
		feature: "my orders ",
	
		story: "my orders",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

// ---------- helper ----------
TestObject makeTO(String xpath) {
	TestObject to = new TestObject()
	to.addProperty("xpath", ConditionType.EQUALS, xpath)
	return to
}

// ===============================
// Browser
// ===============================
UIActions.openBrowser(
	"https://www.zumrafood.com/en",
	"Open ZumraFood Website"
)

// ===============================
// Cookies
// ===============================
UIActions.loadCookies(
	"cookies.data",
	"Load Cookies"
)

UIActions.refresh(
	"Refresh Page"
)

UIActions.waitForPageLoad(
	20,
	"Wait For Page Load"
)

// ===============================
// Profile
// ===============================
UIActions.click(
	findTestObject('delete address/Page_Login  Zumra - The Republic of Asian I_bb4b1d/span_Welcome'),
	"Click Welcome"
)

// ===============================
// My Orders
// ===============================
TestObject myOrders = makeTO("//span[normalize-space()='My Orders']")

UIActions.waitForElementClickable(
	myOrders,
	10,
	"Wait My Orders"
)

UIActions.click(
	myOrders,
	"Click My Orders"
)

UIActions.comment(
	"VERIFY MY ORDERS"
)

// ===============================
// ORDER ID
// ===============================
TestObject orderId =
	makeTO("//span[contains(@class,'zf-order-list-card__id-value')]")

UIActions.waitForElementVisible(
	orderId,
	10,
	"Wait Order ID"
)

String idText =
	UIActions.getText(
		orderId,
		"Get Order ID"
	).trim()

assert idText.startsWith("#")

// ===============================
// ORDER DATE
// ===============================
TestObject orderDate =
	makeTO("//span[contains(@class,'zf-order-list-card__date')]")

UIActions.waitForElementVisible(
	orderDate,
	10,
	"Wait Order Date"
)

String dateText =
	UIActions.getText(
		orderDate,
		"Get Order Date"
	).trim()

assert dateText.startsWith("On")

// ===============================
// ORDER IMAGE
// ===============================
TestObject orderImage =
	makeTO("//div[contains(@class,'zf-order-thumb')]//div[contains(@class,'v-image__image')]")

UIActions.waitForElementPresent(
	orderImage,
	10,
	"Wait Order Image"
)

String style =
	UIActions.getAttribute(
		orderImage,
		"style",
		"Get Image Style"
	)

assert style.contains("background-image")

// ===============================
// ORDER ARROW
// ===============================
TestObject orderArrow =
	makeTO("//div[contains(@class,'zf-order-list-card__arrow')]")

UIActions.waitForElementClickable(
	orderArrow,
	10,
	"Wait Order Arrow"
)

// ===============================
// ORDER STATUS
// ===============================
TestObject orderStatus = makeTO(
	"(//span[contains(@class,'zf-order-list-card__status')]//span[contains(@class,'v-chip__content')])[1]"
)

UIActions.waitForElementPresent(
	orderStatus,
	10,
	"Wait Order Status"
)

UIActions.waitForElementVisible(
	orderStatus,
	10,
	"Wait Status Visible"
)

String statusText = ""

for (int i = 0; i < 10; i++) {

	statusText = UIActions.getAttribute(
		orderStatus,
		"textContent",
		"Get Status Text"
	).trim()

	if (statusText != "")
		break

	UIActions.delay(
		1,
		"Wait For Status"
	)
}

UIActions.comment(
	"STATUS = [" + statusText + "]"
)

assert statusText != ""
assert statusText in ["Canceled", "Delivered", "Pending", "Processing"]

UIActions.comment(
	"MY ORDERS VERIFIED SUCCESSFULLY"
)

UIActions.closeBrowser(
	"Close Browser"
)