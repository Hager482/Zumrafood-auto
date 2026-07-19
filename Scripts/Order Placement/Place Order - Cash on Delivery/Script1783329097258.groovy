import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.Cookie as Cookie
import org.openqa.selenium.WebDriver as WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import org.openqa.selenium.WebElement as WebElement
import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import framework.ReportMetadata


ReportMetadata.set(
	
		module: "Order Placement",
	
		feature: "CHeckout Process",
	
		story: "Place an order and cancel it",
	
		priority: "High",
	
		severity: "Critical",
	
		requirement: "LOGIN-003"
	
	)

UIActions.openBrowser(
    "https://www.zumrahub.com/en",
    "Open Zumrahub Website"
)

UIActions.loadCookies(
    "cookies.data",
    "Load User Cookies"
)

UIActions.refresh(
    "Refresh Website"
)

UIActions.waitForPageLoad(
    10,
    "Wait For Home Page"
)

UIActions.scrollToElement(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Card Object"),
    0,
    "Scroll To Product Card"
)

TestObject addToCartBtn = findTestObject(
    "Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/button_px-0 v-btn v-btn-has-bg theme-light v-siz"
)

UIActions.scrollToElement(
    addToCartBtn,
    10,
    "Scroll To Add To Cart Button"
)

UIActions.waitForElementVisible(
    addToCartBtn,
    10,
    "Wait Add To Cart Button Visible"
)

UIActions.jsClick(
    addToCartBtn,
    "Open Product Details"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/span_1 Carton"),
    "Select Carton Quantity"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/button_Add to cart"),
    "Add Product To Cart"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/button_14"),
    "Open Cart"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/a_CHECKOUT"),
    "Click Checkout"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Cart  Zumra - The Republic of Asian In_764023/button_Proceed To Checkout"),
    "Proceed To Checkout"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Cart  Zumra - The Republic of Asian In_764023/div_Cairo Cairo, Building Cairo"),
    "Select Delivery Address"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Cart  Zumra - The Republic of Asian In_764023/button_Confirm  Proceed"),
    "Confirm Address"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/div_9"),
    "Select Delivery Date"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/div_Evening"),
    "Select Delivery Time"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/button_Confirm"),
    "Confirm Delivery Slot"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/div_Cash On Delivery"),
    "Select Cash On Delivery"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Cart  Zumra - The Republic of Asian In_764023/button_Proceed To Checkout"),
    "Proceed To Payment"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order"),
    "Confirm Order"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Cart  Zumra - The Republic of Asian In_764023/button_Proceed To Checkout"),
    "Continue After Confirmation"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/a_Cancel Order"),
    "Cancel Order"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Order Details  Zumra - The Republic of_8b2162/svg_img"),
    "Open Cancel Reason"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Order Details  Zumra - The Republic of_8b2162/div_Order placed by mistake"),
    "Select Cancel Reason"
)

UIActions.click(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Order Details  Zumra - The Republic of_8b2162/button_Submit"),
    "Submit Cancel Request"
)

UIActions.verifyElementVisible(
    findTestObject("Order Placement Objects/Place Order - Cash on Delivery/Page_Zumra - The Republic of Asian Ingredients/span_Cancel order request submitted successfully"),
    "Verify Cancel Request Success Message"
)

UIActions.closeBrowser(
    "Close Browser"
)