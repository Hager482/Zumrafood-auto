import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart management",
	
		feature: "cart empty state ",
	
		story: "cart empty state",
	
		priority: "low",
	
		severity: "low",
	
	
	
	)

UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// ===== Open Cart =====
UIActions.click(
    findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'),
    "Open Cart"
)

// ===== Wait =====
UIActions.waitForPageLoad(
    20,
    "Wait For Cart Page"
)

// ===== Verify Empty Cart Message =====
UIActions.verifyElementText(
    findTestObject('Cart empty/Page_Cart  Zumra - The Republic of Asian In_764023/div_Add items to your cart and view them here be'),
    'Add items to your cart and view them here before you checkout.',
    "Verify Empty Cart Message"
)

// ===== Verify Message Visible =====
UIActions.verifyElementVisible(
    findTestObject('Cart empty/Page_Cart  Zumra - The Republic of Asian In_764023/div_Add items to your cart and view them here be'),
    "Verify Empty Cart Message Visible"
)

// ===== Verify Continue Shopping Button =====
UIActions.verifyElementClickable(
    findTestObject('Cart empty/Page_1 new message/a_Continue shopping'),
    "Verify Continue Shopping Button"
)

// ===== Click Continue Shopping =====
UIActions.click(
    findTestObject('Cart empty/Page_1 new message/a_Continue shopping'),
    "Click Continue Shopping"
)

// ===== Verify URL =====
UIActions.verifyMatch(
    UIActions.getUrl(),
    '.*https://www\\.zumrafood\\.com/en.*',
    true,
    "Verify Home URL"
)

// ===== Close Browser =====
UIActions.closeBrowser(
    "Close Browser"
)