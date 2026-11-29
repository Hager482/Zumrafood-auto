import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "addresses",
	
		feature: "delete address",
	
		story: "delete addresses",
	
		priority: "low",
	
		severity: "low",
	
	
	
	)

// ===== OPEN WEBSITE =====
UIActions.openBrowser('https://www.zumrafood.com/en/', "Open ZumraFood Website")

// ===== LOGIN =====
CustomKeywords.'auth.Login.loginWithOTP'('01800001919')

UIActions.waitForPageLoad(20, "Wait for Home Page")

// ===== OPEN SHIPPING ADDRESSES =====
UIActions.click(
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
	"Open Profile Menu"
)

UIActions.waitForPageLoad(20, "Wait for Home Page")

UIActions.click(
	findTestObject('delete address/Page_1 new message/div_Shipping Addresses'),
	"Open Shipping Addresses"
)

// ===== CHECK IF DELETE BUTTON EXISTS =====
TestObject deleteBtn = findTestObject('delete address/Page_1 new message/button_Delete')

boolean hasAddress = UIActions.verifyElementPresent(
	deleteBtn,
	5,
	"Check Address Exists"
)

if (hasAddress) {

	UIActions.comment(
		"Address exists → deleting it",
		"Delete Existing Address"
	)
	
	UIActions.click(deleteBtn, "Click Delete Button")
	
		UIActions.click(
			findTestObject('delete address/Page_1 new message/button_Delete_1'),
			"Confirm Delete Address"
		)


	UIActions.verifyElementText(
		findTestObject('delete address/Page_Zumra - The Republic of Asian Ingredients/span_Address deleted successfully'),
		'Address deleted successfully',
		"Verify Address Deleted Successfully"
	)

} else {

	UIActions.comment(
	"No address found → skipping delete step",
	"Skip Delete Address"
)

}

UIActions.closeBrowser("Close Browser")