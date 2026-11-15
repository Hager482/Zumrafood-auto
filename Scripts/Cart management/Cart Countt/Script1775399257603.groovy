import framework.UIActions

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart management",
	
		feature: "cart count",
	
		story: "cart count",
	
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

println("Cookies loaded successfully")

// ===== Refresh =====
UIActions.refresh(
    "Refresh After Loading Cookies"
)

// ===== Wait =====
UIActions.waitForPageLoad(
    10,
    "Wait For Page Load"
)

// ===== Add Random Items =====
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    3
)

// ===== Close Browser =====
UIActions.closeBrowser(
    "Close Browser"
)