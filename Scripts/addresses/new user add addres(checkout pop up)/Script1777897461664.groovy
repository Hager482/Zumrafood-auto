import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject

import framework.ReportMetadata
import com.kms.katalon.core.testobject.ConditionType

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import java.util.Arrays
import java.util.Random

import framework.ReportMetadata

import org.openqa.selenium.Keys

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
CustomKeywords.'auth.Login.loginWithOTP'('01800046499', '8709')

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
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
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

	// ===== VERIFY ADDRESS DELETED =====

TestObject deletedMessage = new TestObject()
deletedMessage.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//*[contains(text(),'Address deleted successfully')]"
)

boolean messageDisplayed = false

for (int i = 0; i < 10; i++) {

    if (UIActions.verifyElementPresent(
        deletedMessage, 1, "Check Delete Success Message"
    )) {
        messageDisplayed = true
        break
    }

   
}

assert messageDisplayed : "Address deleted success message was not displayed"

UIActions.comment("Address deleted successfully")

} else {

	UIActions.comment("No address found. Skipping delete.")

}

UIActions.closeBrowser("Close Browser")