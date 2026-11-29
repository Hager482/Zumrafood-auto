import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart actions",
	
		feature: "clear cart",
	
		story: "clear cart",
	
		priority: "low",
	
		severity: "low",
	
	
	
	)

UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// ===== Load Cookies =====
UIActions.loadCookies(
    "cookies.data",
    "Load Login Cookies"
)

// ===== Refresh =====
UIActions.refresh("Refresh After Loading Cookies")

// ===== Wait =====
UIActions.waitForPageLoad(
    20,
    "Wait For Home Page"
)

// ===== Add Random Items =====
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    2
)

// ===== Open Cart =====
UIActions.click(
    findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'),
    "Open Cart"
)

// ===== Clear Cart =====
UIActions.click(
    findTestObject('Remove from cart/clearbutton'),
    "Click Clear Cart"
)

UIActions.click(
    findTestObject('Remove from cart/confirm clear'),
    "Confirm Clear Cart"
)

// ===== Verify Empty Cart =====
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

// ===== Continue Shopping =====
UIActions.click(
    findTestObject('Cart empty/Page_1 new message/a_Continue shopping'),
    "Click Continue Shopping"
)

// ===== Wait =====
UIActions.waitForPageLoad(
	20,
	"Wait For Home Page"
)

UIActions.verifyMatch(
    UIActions.getUrl(),
    '.*zumrafood\\.com/en.*',
    true,
    "Verify Home URL"
)
// ===== Close Browser =====
UIActions.closeBrowser(
    "Close Browser"
)