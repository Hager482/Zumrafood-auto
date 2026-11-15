import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart actions",
	
		feature: "dec qty at cart",
	
		story: "dec qty at cart",
	
		priority: "med",
	
		severity: "med",
	
	
	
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
UIActions.refresh(
    "Refresh After Loading Cookies"
)

// ===== Wait =====
UIActions.waitForPageLoad(
    20,
    "Wait For Home Page"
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

// ===== Decrease Quantity =====
TestObject minusBtn = findTestObject('Object Repository/inc count/Page_1 new message/dec qty')
TestObject cartCount = findTestObject('Cart count/Page_1 new message/a_4')

CustomKeywords.'actions.CartActions.decreaseQty'(
    minusBtn,
    cartCount,
    1
)

// ===== Close Browser =====
UIActions.closeBrowser(
    "Close Browser"
)