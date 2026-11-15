import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "addresses",
	
		feature: "pop up address first time",
	
		story: "pop up address first time",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)


UIActions.openBrowser("https://www.zumrafood.com/en", "Open ZumraFood Website")

// ===== LOGIN =====
CustomKeywords.'auth.Login.loginWithOTP'('01800010101', '8709')

UIActions.waitForPageLoad(20, "Wait For Home Page")

// ===== ADD PRODUCT =====
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
	'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
	'Cart count/Page_1 new message/a_4',
	1
)

// ===== PLACE ORDER =====
CustomKeywords.'actions.handlepopupaddress.placeOrder'()


// ===== CANCEL ORDER =====
CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

// ===== OPEN SHIPPING ADDRESSES =====
UIActions.click(
	findTestObject('delete address/Page_Login  Zumra - The Republic of Asian I_bb4b1d/span_Welcome'),
	"Open Profile Menu"
)

UIActions.click(
	findTestObject('delete address/Page_1 new message/div_Shipping Addresses'),
	"Open Shipping Addresses"
)

// ===== CHECK IF DELETE BUTTON EXISTS =====
TestObject deleteBtn =
	findTestObject('delete address/Page_1 new message/button_Delete')

boolean hasAddress =
	UIActions.verifyElementPresent(
		deleteBtn,
		5,
		"Verify Delete Address Button"
	)

if (hasAddress) {

	UIActions.comment("Address exists. Deleting address.")

	UIActions.click(
		deleteBtn,
		"Click Delete Button"
	)

	UIActions.click(
		findTestObject('delete address/Page_1 new message/button_Delete_1'),
		"Confirm Delete Address"
	)

	UIActions.verifyElementText(
		findTestObject(
			'delete address/Page_Zumra - The Republic of Asian Ingredients/span_Address deleted successfully'
		),
		'Address deleted successfully',
		"Verify Address Deleted Successfully"
	)

} else {

	UIActions.comment("No address found. Skipping delete.")

}

UIActions.closeBrowser("Close Browser")