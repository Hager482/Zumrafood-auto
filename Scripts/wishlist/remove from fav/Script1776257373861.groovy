import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import com.kms.katalon.core.webui.driver.DriverFactory

import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.By

import java.util.Arrays
import java.util.Random
import java.util.HashSet


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "wishlist  ",
	
		feature: "remove from fav ",
	
		story: "remove from fav",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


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

WebDriver driver = DriverFactory.getWebDriver()

cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}

println('Cookies loaded successfully')


// =====================================================
// REFRESH TO APPLY SESSION
// =====================================================

UIActions.refresh()


// CustomKeywords.'auth.Login.loginWithOTP'('1800905055', '8709')

UIActions.waitForPageLoad(20)


// =====================================================
// STEP 1: GET COUNT BEFORE
// =====================================================

TestObject wishlistCountObj = new TestObject()

wishlistCountObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[normalize-space()='Wishlist']/ancestor::div[contains(@class,'profile-tabs__tab')]//span[contains(@class,'font-13')]"
)


UIActions.click(
    findTestObject(
        'add to fav/Page_1 new message/span_Welcome'
    )
)

UIActions.waitForElementVisible(
    wishlistCountObj,
    5
)


int countBefore = Integer.parseInt(
    UIActions
        .getText(wishlistCountObj)
        .trim()
        .replaceAll("[^0-9]", "")
)

println(
    "🛒 Wishlist BEFORE = " + countBefore
)


// =====================================================
// STEP 2: GO HOME
// =====================================================

UIActions.click(
    findTestObject(
        'add to fav/Page_Login  Zumra - The Republic of Asian I_bb4b1d/home'
    )
)

UIActions.waitForPageLoad(10)


// =====================================================
// STEP 3: PRODUCTS
// =====================================================

TestObject productsObj = new TestObject()

productsObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'product')]"
)


List<WebElement> products =
    UIActions.findWebElements(
        productsObj,
        20
    )


assert products.size() > 0 :
    "❌ No products found"


Set used = new HashSet<>()

int actionCount = 1


// =====================================================
// STEP 4: CLEAN TOGGLE LOGIC
// =====================================================

while (used.size() < actionCount) {

    products =
        UIActions.findWebElements(
            productsObj,
            20
        )


    int index =
        new Random().nextInt(
            products.size()
        )


    if (!used.contains(index)) {

        used.add(index)

        WebElement product = products[index]


        // =====================================================
        // GET PRODUCT NAME
        // =====================================================

        String name = product.findElement(
            By.xpath(
                ".//p[contains(@class,'item-card__name')]"
            )
        ).getText().trim()


        println(
            "🧪 Checking: " + name
        )


        // =====================================================
        // ONLY REMOVE IF ALREADY IN WISHLIST
        // =====================================================

        List<WebElement> removeBtn =
            product.findElements(
                By.xpath(
                    ".//button[@aria-label='Remove Item']"
                )
            )


        if (removeBtn.size() > 0) {

            println(
                "🗑️ Removing item"
            )


            UIActions.executeJavaScript(
                "arguments[0].click();",
                Arrays.asList(removeBtn[0])
            )


            UIActions.delay(2)


        } else {

            println(
                "⚠️ Not in wishlist → skipping (no fake click)"
            )
        }
    }
}


// =====================================================
// STEP 5: GET COUNT AFTER
// =====================================================

UIActions.click(
    findTestObject(
        'add to fav/Page_1 new message/span_Welcome'
    )
)

UIActions.waitForElementVisible(
    wishlistCountObj,
    5
)


int countAfter = Integer.parseInt(
    UIActions
        .getText(wishlistCountObj)
        .trim()
        .replaceAll("[^0-9]", "")
)


println(
    "🛒 Wishlist AFTER = " + countAfter
)


// =====================================================
// STEP 6: VALIDATION
// =====================================================

println(
    "📌 BEFORE = " + countBefore
)

println(
    "📌 AFTER  = " + countAfter
)


assert countAfter != countBefore :
    "❌ Wishlist count did not change"


println(
    "✅ Wishlist toggle working correctly"
)


// =====================================================
// CLOSE BROWSER
// =====================================================

UIActions.closeBrowser()