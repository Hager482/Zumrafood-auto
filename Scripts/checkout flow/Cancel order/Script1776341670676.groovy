import framework.UIActions

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "checkout flow",
	
		feature: "cancel order ",
	
		story: "cancel order",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)

UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// ===== LOAD COOKIES =====
UIActions.loadCookies(
    "cookies.data",
    "Load Login Cookies"
)

println("Cookies loaded successfully")

// ===== REFRESH =====
UIActions.refresh(
    "Refresh After Loading Cookies"
)

// ===== WAIT FOR PAGE =====
UIActions.waitForPageLoad(
    20,
    "Wait For Page Load"
)

// ===== ADD PRODUCTS =====
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    1
)

// ===== PLACE ORDER =====
CustomKeywords.'actions.OrderActions.placeOrder'()

// ===== CANCEL ORDER =====
CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

// ===== CLOSE BROWSER =====
UIActions.closeBrowser(
    "Close Browser"
)