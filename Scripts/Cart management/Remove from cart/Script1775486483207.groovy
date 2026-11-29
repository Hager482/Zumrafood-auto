import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart management",
	
		feature: "remove from cart ",
	
		story: "remove from cart",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// ===== Add Random Items =====
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
	'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
	'Cart count/Page_1 new message/a_4',
	3
)

// ===== Open Cart =====
UIActions.click(
	findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'),
	"Open Cart"
)

UIActions.waitForPageLoad(
	20,
	"Wait For Cart Page"
)

// ===== REMOVE ALL CART ITEMS =====
TestObject removeBtn = new TestObject()
removeBtn.addProperty(
	'xpath',
	ConditionType.EQUALS,
	"//button[.//span[normalize-space(text())='Remove']]"
)

while (UIActions.verifyElementPresent(removeBtn, 3)) {

    UIActions.click(removeBtn, "Remove Item")

    UIActions.delay(1, "Wait After Remove")
}

println("All items removed from cart")

// ===== ASSERT CART IS EMPTY =====
UIActions.verifyElementText(
	findTestObject('Cart empty/Page_Cart  Zumra - The Republic of Asian In_764023/div_Add items to your cart and view them here be'),
	'Add items to your cart and view them here before you checkout.',
	"Verify Empty Cart Message"
)

UIActions.verifyElementVisible(
	findTestObject('Cart empty/Page_Cart  Zumra - The Republic of Asian In_764023/div_Add items to your cart and view them here be'),
	"Verify Empty Cart Message Visible"
)

UIActions.verifyElementClickable(
	findTestObject('Cart empty/Page_1 new message/a_Continue shopping'),
	"Verify Continue Shopping Button"
)

UIActions.click(
	findTestObject('Cart empty/Page_1 new message/a_Continue shopping'),
	"Click Continue Shopping"
)

UIActions.verifyMatch(
    UIActions.getUrl(),
    '.*zumrafood\\.com/en.*',
    true,
    "Verify Home URL"
)

UIActions.closeBrowser(
	"Close Browser"
)