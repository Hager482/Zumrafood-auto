import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.By

import com.kms.katalon.core.webui.driver.DriverFactory

import java.util.Arrays

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "wishlist  ",
	
		feature: "remove from saveforlater ",
	
		story: "remove from saveforlater",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)



// =====================================================
// SAFE PARSER
// =====================================================

def getCount = { TestObject obj ->

    String text = UIActions.getText(obj)

    String cleaned =
        text.replaceAll("[^0-9]", "")

    return cleaned ?
        cleaned.toInteger() :
        0
}




// ===============================
// Browser
// ===============================
UIActions.openBrowser(
	"https://www.zumrafood.com/en",
	"Open ZumraFood Website"
)


// =====================================================
// LOAD COOKIES
// =====================================================

File file = new File("cookies.data")

def cookies = file.withObjectInputStream { input ->
    input.readObject()
}


// =====================================================
// ADD COOKIES
// =====================================================

WebDriver driver =
    DriverFactory.getWebDriver()

cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}

println(
    'Cookies loaded successfully'
)


// =====================================================
// REFRESH TO APPLY SESSION
// =====================================================

UIActions.refresh()


// CustomKeywords.'auth.Login.loginWithOTP'('1800905055', '8709')

UIActions.waitForPageLoad(20)


// =====================================================
// ADD TO CART
// =====================================================

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    3
)


// =====================================================
// OPEN CART
// =====================================================

TestObject cartIcon =
    findTestObject(
        'Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'
    )

UIActions.scrollToElement(
    cartIcon,
    10
)

UIActions.waitForElementClickable(
    cartIcon,
    10
)

UIActions.click(cartIcon)


// =====================================================
// OBJECTS
// =====================================================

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


// =====================================================
// BEFORE COUNTS
// =====================================================

UIActions.waitForElementVisible(
    cartCountObj,
    10
)

UIActions.waitForElementVisible(
    sflCountObj,
    10
)

int cartBefore =
    getCount(cartCountObj)

int sflBefore =
    getCount(sflCountObj)


println(
    "🛒 Cart BEFORE = " + cartBefore
)

println(
    "💾 SFL BEFORE = " + sflBefore
)


// =====================================================
// SAVE FOR LATER
// =====================================================

UIActions.scrollToElement(
    saveBtn,
    10
)

UIActions.waitForElementClickable(
    saveBtn,
    10
)

UIActions.click(saveBtn)


UIActions.waitForElementVisible(
    sflCountObj,
    10
)


int cartAfterSave =
    getCount(cartCountObj)

int sflAfterSave =
    getCount(sflCountObj)


// =====================================================
// VERIFY SAVE FOR LATER COUNTS
// =====================================================

UIActions.verifyEqual(
    cartAfterSave,
    cartBefore - 1,
    "Verify Cart Count After Save For Later"
)

UIActions.verifyEqual(
    sflAfterSave,
    sflBefore + 1,
    "Verify Saved For Later Count After Save"
)


// =====================================================
// OPEN SAVED FOR LATER
// =====================================================

TestObject sflDropdown =
    new TestObject()

sflDropdown.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//button[.//span[contains(text(),'Saved for The Later')]]"
)


UIActions.scrollToElement(
    sflDropdown,
    10
)

UIActions.waitForElementClickable(
    sflDropdown,
    10
)

UIActions.click(sflDropdown)


// =====================================================
// REMOVE FROM SAVED FOR LATER
// =====================================================

// Baseline BEFORE remove

int cartBeforeRemove =
    getCount(cartCountObj)

int sflBeforeRemove =
    getCount(sflCountObj)


// =====================================================
// SAFE XPATH
// ONLY INSIDE SAVED FOR LATER SECTION
// =====================================================

TestObject removeBtn =
    new TestObject()

removeBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'saved-item__panel-content')]//button[.//span[normalize-space()='Remove']]"
)


// =====================================================
// SCROLL + CLICK REMOVE
// =====================================================

UIActions.scrollToElement(
    removeBtn,
    10
)

UIActions.waitForElementClickable(
    removeBtn,
    10
)


WebElement removeEl =
    UIActions.findWebElement(
        removeBtn,
        10
    )


UIActions.executeJavaScript(
    "arguments[0].click();",
    Arrays.asList(removeEl),
    "Remove Saved For Later Item"
)


// =====================================================
// WAIT FOR UI UPDATE
// =====================================================

UIActions.waitForElementNotPresent(
    removeBtn,
    10
)


// =====================================================
// FINAL COUNTS
// =====================================================

int cartFinal =
    getCount(cartCountObj)

int sflFinal =
    getCount(sflCountObj)


// =====================================================
// ASSERTIONS
// =====================================================

// Cart must NOT change

UIActions.verifyEqual(
    cartFinal,
    cartBeforeRemove,
    "Verify Cart Count After Remove"
)


// SFL must decrease by 1

UIActions.verifyEqual(
    sflFinal,
    sflBeforeRemove - 1,
    "Verify Saved For Later Count After Remove"
)


println(
    "🛒 FINAL CART = " + cartFinal
)

println(
    "💾 FINAL SFL = " + sflFinal
)


// =====================================================
// CLOSE BROWSER
// =====================================================

UIActions.closeBrowser()