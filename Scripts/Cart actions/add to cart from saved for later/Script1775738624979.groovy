import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart actions",
	
		feature: "add to cart from save for later",
	
		story: "add to cart from from save for later",
	
		priority: "med",
	
		severity: "med",
	
	
	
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

UIActions.refresh(
    "Refresh After Cookies"
)

UIActions.waitForPageLoad(
    20,
    "Wait After Login"
)



// ===== ADD ITEMS =====

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    3
)



// ===== OPEN CART =====

TestObject cartIcon =
findTestObject(
'Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'
)


UIActions.scrollToElement(
    cartIcon,
    10,
    "Scroll Cart Icon"
)

UIActions.click(
    cartIcon,
    "Open Cart"
)



// ===== OBJECTS =====

TestObject saveBtn =
findTestObject(
'save for later/Page_Login  Zumra - The Republic of Asian Ingredients/button_Save For Later'
)


TestObject cartCountObj =
findTestObject(
'Cart count/Page_1 new message/a_4'
)


TestObject sflCountObj =
findTestObject(
'save for later/Page_1 new message/saved for later'
)



// ===== BEFORE COUNTS =====

UIActions.waitForElementVisible(
    cartCountObj,
    10
)

UIActions.waitForElementVisible(
    sflCountObj,
    10
)


int cartBefore =
UIActions.getNumberFromText(cartCountObj)


int sflBefore =
UIActions.getNumberFromText(sflCountObj)



// ===== SAVE FOR LATER =====

UIActions.scrollToElement(
    saveBtn,
    10,
    "Scroll Save For Later"
)


UIActions.click(
    saveBtn,
    "Save Product For Later"
)



TestObject saveButtonLocator =
new TestObject()

saveButtonLocator.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[contains(.,'Save For Later')]"
)


UIActions.waitForElementNotPresent(
    saveButtonLocator,
    10,
    "Wait Save Button Removed"
)



// ===== VERIFY COUNTS =====

int cartAfterSave =
UIActions.getNumberFromText(cartCountObj)


int sflAfterSave =
UIActions.getNumberFromText(sflCountObj)


UIActions.verifyEqual(
    cartAfterSave,
    cartBefore - 1,
    "Verify Cart Count Decreased"
)


UIActions.verifyEqual(
    sflAfterSave,
    sflBefore + 1,
    "Verify Saved Count Increased"
)



// ===== OPEN SAVED FOR LATER =====

TestObject sflDropdown =
new TestObject()

sflDropdown.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[.//span[contains(text(),'Saved for The Later')]]"
)


UIActions.click(
    sflDropdown,
    "Open Saved For Later"
)



// ===== ADD BACK TO CART =====

TestObject addToCartBtn =
new TestObject()

addToCartBtn.addProperty(
    "xpath",
    ConditionType.CONTAINS,
    "//button[contains(.,'Add To Cart')]"
)


UIActions.scrollToElement(
    addToCartBtn,
    10,
    "Scroll Add To Cart"
)


UIActions.jsClick(
    addToCartBtn,
    "Add Product Back To Cart"
)



UIActions.delay(
    2,
    "Wait Cart Update"
)



// ===== FINAL VERIFY =====

int cartFinal =
UIActions.getNumberFromText(cartCountObj)


int sflFinal =
UIActions.getNumberFromText(sflCountObj)


UIActions.verifyEqual(
    cartFinal,
    cartBefore,
    "Verify Cart Restored"
)


UIActions.verifyEqual(
    sflFinal,
    sflBefore,
    "Verify Saved For Later Restored"
)


UIActions.closeBrowser(
    "Close Browser"
)