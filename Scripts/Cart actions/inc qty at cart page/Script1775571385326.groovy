import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart actions",
	
		feature: "inc qty at cart",
	
		story: "inc qty at cart",
	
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

println("Cookies loaded successfully")

// ===== Refresh =====
UIActions.refresh(
    "Refresh After Loading Cookies"
)

// ===== Wait =====
UIActions.waitForPageLoad(
    20,
    "Wait After Login"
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

// ===== Increase Quantity =====
TestObject cartCount = findTestObject(
    'Cart count/Page_1 new message/a_4'
)

CustomKeywords.'actions.CartActions.increaseQty'(
    cartCount,
    2
)

// ===== Close Browser =====
UIActions.closeBrowser(
    "Close Browser"
)