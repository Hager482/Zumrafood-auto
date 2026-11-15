import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject

import org.openqa.selenium.WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "wishlist  ",
	
		feature: "saveforlater ",
	
		story: " saveforlater",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


// =====================================================
// OPEN & LOGIN
// =====================================================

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
// ADD ITEMS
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
// FUNCTION
// =====================================================

int getCount(TestObject obj) {

    String txt =
        UIActions.getText(obj).trim()

    String cleaned =
        txt.replaceAll("[^0-9]", "")

    return cleaned ?
        cleaned.toInteger() :
        0
}


// =====================================================
// BEFORE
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
    "Cart Before: " + cartBefore
)

println(
    "Saved Before: " + sflBefore
)


// =====================================================
// ACTION - SAVE FOR LATER
// =====================================================

UIActions.scrollToElement(
    saveBtn,
    10
)

UIActions.waitForElementVisible(
    saveBtn,
    10
)

UIActions.waitForElementClickable(
    saveBtn,
    10
)

UIActions.click(
    saveBtn,
    "Save Item For Later"
)


// =====================================================
// WAIT FOR SFL COUNT UPDATE
// =====================================================

int timeout = 10
int elapsed = 0

while (elapsed < timeout) {

    int currentSFL =
        getCount(sflCountObj)

    if (currentSFL == sflBefore + 1) {
        break
    }

    UIActions.delay(
        1,
        "Wait For Saved For Later Count Update"
    )

    elapsed++
}


// =====================================================
// AFTER
// =====================================================

int cartAfter =
    getCount(cartCountObj)

int sflAfter =
    getCount(sflCountObj)


println(
    "Cart After: " + cartAfter
)

println(
    "Saved After: " + sflAfter
)


// =====================================================
// VERIFY
// =====================================================

UIActions.verifyEqual(
    cartAfter,
    cartBefore - 1,
    "Verify Cart Count Decreased"
)

UIActions.verifyEqual(
    sflAfter,
    sflBefore + 1,
    "Verify Saved For Later Count Increased"
)


// =====================================================
// CLOSE
// =====================================================

UIActions.closeBrowser()