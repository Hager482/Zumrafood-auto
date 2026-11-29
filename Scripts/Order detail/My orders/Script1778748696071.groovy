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
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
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
// ===============================
// ORDER IMAGE
// ===============================
TestObject orderImage = makeTO(
    "//div[contains(@class,'zf-order-thumb')]//img[contains(@class,'v-img__img')]"
)

UIActions.waitForElementVisible(
    orderImage,
    10,
    "Wait Order Image"
)

String imageSrc = UIActions.getAttribute(
    orderImage,
    "src",
    "Get Order Image Source"
)

assert imageSrc != null && imageSrc.trim() != "" :
    "Order image source is empty"

UIActions.comment("ORDER IMAGE = " + imageSrc)


// ===============================
// REORDER BUTTON
// ===============================
TestObject reorderButton = makeTO(
	"//button[contains(@class,'zf-order-list-card__reorder-btn')]"
)

UIActions.waitForElementVisible(
	reorderButton,
	10,
	"Wait Reorder Button"
)

UIActions.waitForElementClickable(
	reorderButton,
	10,
	"Wait Reorder Button Clickable"
)

assert UIActions.verifyElementPresent(
	reorderButton,
	5
) : "Reorder button is not displayed"

UIActions.comment(
	"REORDER BUTTON VERIFIED SUCCESSFULLY"
)

// ===============================
// ORDER ARROW
// ===============================
TestObject orderArrow =
	makeTO("//button[contains(@class,'zf-order-list-card__details-btn')]")

UIActions.waitForElementClickable(
	orderArrow,
	10,
	"Wait Order Arrow"
)

// ===============================
// ORDER STATUS
// ===============================
TestObject orderStatus = makeTO(
	"(//span[contains(@class,'zf-order-list-card__status')])[2]"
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