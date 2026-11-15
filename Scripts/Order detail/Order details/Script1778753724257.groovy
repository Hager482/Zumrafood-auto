import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "order details module  ",
	
		feature: "order details ",
	
		story: "order details",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

// ---------- helper ----------
TestObject makeTO(String xpath) {
	TestObject to = new TestObject()
	to.addProperty("xpath", ConditionType.EQUALS, xpath)
	return to
}

// =====================
// 1. OPEN BROWSER
// =====================
UIActions.openBrowser(
	"https://www.zumrafood.com/en",
	"Open Browser"
)

// =====================
// 2. LOAD COOKIES
// =====================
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

// =====================
// 3. OPEN PROFILE
// =====================
UIActions.comment(
	"OPEN PROFILE"
)

UIActions.click(
	findTestObject('delete address/Page_Login  Zumra - The Republic of Asian I_bb4b1d/span_Welcome'),
	"Click Welcome"
)

// =====================
// 4. OPEN MY ORDERS
// =====================
UIActions.comment(
	"OPEN MY ORDERS"
)

TestObject myOrders = makeTO(
	"//span[normalize-space()='My Orders']"
)

UIActions.waitForElementClickable(
	myOrders,
	10,
	"Wait My Orders"
)

UIActions.click(
	myOrders,
	"Click My Orders"
)

// =====================
// 5. OPEN ORDER DETAILS
// =====================
UIActions.comment(
	"OPEN ORDER DETAILS"
)

TestObject orderArrow = makeTO(
	"//div[contains(@class,'zf-order-list-card__arrow')]"
)

UIActions.waitForElementClickable(
	orderArrow,
	10,
	"Wait Order Arrow"
)

UIActions.click(
	orderArrow,
	"Click Order Arrow"
)

// =====================
// 6. STEP / PROGRESS
// =====================
UIActions.comment(
	"VERIFY STEP PROGRESS"
)

TestObject step = makeTO(
	"//div[contains(@class,'order-details-stepper__dot') and contains(@class,'is-active')]"
)

UIActions.verifyElementPresent(
	step,
	10,
	"Verify Active Step"
)

TestObject stepLabel = makeTO(
	"//div[contains(@class,'order-details-stepper__label--first')]"
)

String stepText = UIActions.getText(
	stepLabel,
	"Get Step Text"
).trim()

UIActions.log(
	"STEP = ${stepText}"
)

assert stepText in [
	"Processing",
	"Ready For Ship",
	"Out For Delivery",
	"Delivered"
]

// =====================
// 7. ORDER META
// =====================
UIActions.comment(
	"VERIFY ORDER META"
)

TestObject orderId = makeTO(
	"//div[contains(@class,'order-details-meta__title')]"
)

TestObject orderDate = makeTO(
	"//div[contains(@class,'order-details-meta__sub')]"
)

UIActions.verifyElementPresent(orderId, 10, "Verify Order ID")
UIActions.verifyElementPresent(orderDate, 10, "Verify Order Date")

String orderIdText = UIActions.getText(orderId, "Get Order ID")
String orderDateText = UIActions.getText(orderDate, "Get Order Date")

UIActions.log("ORDER ID = ${orderIdText}")
UIActions.log("ORDER DATE = ${orderDateText}")

assert orderIdText.contains("Order ID #")
assert orderDateText.contains("Order Date")

// =====================
// 8. ITEMS
// =====================
UIActions.comment(
	"VERIFY ITEMS"
)

TestObject itemName = makeTO(
	"//div[contains(@class,'order-details-item__name')]"
)

TestObject itemPrice = makeTO(
	"//div[contains(@class,'order-details-item__price')]"
)

UIActions.verifyElementPresent(itemName, 10, "Verify Item Name")
UIActions.verifyElementPresent(itemPrice, 10, "Verify Item Price")

String itemNameText = UIActions.getText(itemName, "Get Item Name").trim()
String itemPriceText = UIActions.getText(itemPrice, "Get Item Price").trim()

UIActions.log("ITEM NAME = ${itemNameText}")
UIActions.log("ITEM PRICE = ${itemPriceText}")

assert itemNameText != ""
assert itemPriceText.contains("EGP")

// =====================
// 9. INVOICE
// =====================
UIActions.comment(
	"VERIFY INVOICE"
)

TestObject subtotal = makeTO(
	"//span[text()='Subtotal']/following-sibling::span"
)

TestObject delivery = makeTO(
	"//span[text()='Delivery Fee']/following-sibling::span"
)

TestObject total = makeTO(
	"//span[text()='Order Total']/following-sibling::span"
)

TestObject payment = makeTO(
	"//span[text()='Payment Method']/following-sibling::span"
)

UIActions.verifyElementPresent(subtotal, 10, "Verify Subtotal")
UIActions.verifyElementPresent(delivery, 10, "Verify Delivery Fee")
UIActions.verifyElementPresent(total, 10, "Verify Total")
UIActions.verifyElementPresent(payment, 10, "Verify Payment Method")

String subtotalText = UIActions.getText(subtotal, "Get Subtotal")
String deliveryText = UIActions.getText(delivery, "Get Delivery Fee")
String totalText = UIActions.getText(total, "Get Total")
String paymentText = UIActions.getText(payment, "Get Payment Method")

UIActions.log("SUBTOTAL = ${subtotalText}")
UIActions.log("DELIVERY = ${deliveryText}")
UIActions.log("TOTAL = ${totalText}")
UIActions.log("PAYMENT = ${paymentText}")

assert subtotalText.contains("EGP")
assert deliveryText.contains("EGP")
assert totalText.contains("EGP")
assert paymentText.trim() != ""

// =====================
// 10. DELIVERY ADDRESS
// =====================
UIActions.comment(
	"VERIFY DELIVERY ADDRESS"
)

TestObject addrName = makeTO(
	"//div[contains(@class,'order-details-address__name')]"
)

TestObject addrLine1 = makeTO(
	"(//div[contains(@class,'order-details-address__line')])[1]"
)

TestObject addrLine2 = makeTO(
	"(//div[contains(@class,'order-details-address__line')])[2]"
)

UIActions.verifyElementPresent(addrName, 10, "Verify Address Name")
UIActions.verifyElementPresent(addrLine1, 10, "Verify Address Line 1")
UIActions.verifyElementPresent(addrLine2, 10, "Verify Address Line 2")

String addrNameText = UIActions.getText(addrName, "Get Address Name").trim()
String addr1Text = UIActions.getText(addrLine1, "Get Address Line 1").trim()
String addr2Text = UIActions.getText(addrLine2, "Get Address Line 2").trim()

UIActions.log("ADDRESS NAME = ${addrNameText}")
UIActions.log("ADDRESS LINE 1 = ${addr1Text}")
UIActions.log("ADDRESS LINE 2 = ${addr2Text}")

assert addrNameText != ""
assert addr1Text != ""
assert addr2Text != ""

UIActions.comment(
	"ORDER DETAILS VERIFIED SUCCESSFULLY"
)

UIActions.closeBrowser(
	"Close Browser"
)