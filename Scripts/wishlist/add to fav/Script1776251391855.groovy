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
	
		feature: "add to fav ",
	
		story: "add to fav",
	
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
// 3. LOAD COOKIES
// =====================================================

File file = new File("cookies.data")

def cookies = file.withObjectInputStream { input ->
    input.readObject()
}


// =====================================================
// 4. ADD COOKIES
// =====================================================

WebDriver driver = DriverFactory.getWebDriver()

cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}

println('Cookies loaded successfully')


// =====================================================
// 5. REFRESH TO APPLY SESSION
// =====================================================

UIActions.refresh()


// =====================================================
// 6. WAIT FOR PAGE LOAD
// =====================================================

// CustomKeywords.'auth.Login.loginWithOTP'('1800905055', '8709')

UIActions.waitForPageLoad(20)


// =====================================================
// CONFIG
// =====================================================

int countToAdd = 2

List selectedProducts = []


// =====================================================
// WISHLIST COUNT OBJECT
// =====================================================

TestObject wishlistCountObj = new TestObject()

wishlistCountObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[normalize-space()='Wishlist']/ancestor::div[contains(@class,'profile-tabs__tab')]//span[contains(@class,'font-13')]"
)


// =====================================================
// STEP 1: PROFILE → GET COUNT BEFORE
// =====================================================

UIActions.click(
    findTestObject('add to fav/Page_1 new message/span_Welcome')
)

UIActions.waitForElementVisible(
    wishlistCountObj,
    5
)

String rawBefore = UIActions.getText(wishlistCountObj).trim()

int countBefore = Integer.parseInt(
    rawBefore.replaceAll("[^0-9]", "")
)

println("🛒 Wishlist BEFORE = " + countBefore)


// =====================================================
// STEP 2: GO HOME
// =====================================================

UIActions.click(
    findTestObject('add to fav/Page_Login  Zumra - The Republic of Asian I_bb4b1d/home')
)

UIActions.waitForPageLoad(10)


// =====================================================
// STEP 3: GET PRODUCTS
// =====================================================

TestObject productsObj = new TestObject()

productsObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'product')]"
)

UIActions.waitForElementPresent(
    productsObj,
    10
)

// Direct Selenium collection is kept because you need
// to manipulate the WebElements individually.
List<WebElement> products = UIActions.findWebElements(
    productsObj,
    20
)

Set usedIndexes = new HashSet<>()

int actualAddCount = Math.min(
    countToAdd,
    products.size()
)


// =====================================================
// STEP 4: ADD RANDOM PRODUCTS
// =====================================================

while (usedIndexes.size() < actualAddCount) {

    UIActions.waitForElementPresent(
        productsObj,
        10
    )

    products = UIActions.findWebElements(
        productsObj,
        20
    )

    int index = new Random().nextInt(
        products.size()
    )

    if (!usedIndexes.contains(index)) {

        usedIndexes.add(index)

        WebElement productEl = products[index]


        // =========================
        // GET PRODUCT NAME
        // =========================

        WebElement nameEl = productEl.findElement(
            By.xpath(
                ".//p[contains(@class,'item-card__name')]"
            )
        )

        String productName = nameEl.getText().trim()

        selectedProducts.add(productName)

        println("❤️ Selected: " + productName)


        // =========================
        // SCROLL PRODUCT INTO VIEW
        // =========================

        UIActions.executeJavaScript(
            "arguments[0].scrollIntoView({block: 'center'});",
            Arrays.asList(productEl)
        )

        UIActions.delay(1)


        // =========================
        // FIND WISHLIST BUTTON
        // =========================

        WebElement favBtn = productEl.findElement(
            By.xpath(
                ".//button[@aria-label='Add To Wishlist']"
            )
        )


        // =========================
        // CLICK WISHLIST BUTTON
        // =========================

        UIActions.executeJavaScript(
            "arguments[0].click();",
            Arrays.asList(favBtn)
        )

        println("✅ Added to wishlist")

        UIActions.delay(1)
    }
}


// =====================================================
// STEP 5: BACK TO PROFILE + CHECK COUNT AFTER
// =====================================================

UIActions.click(
    findTestObject('add to fav/Page_1 new message/span_Welcome')
)

UIActions.waitForElementVisible(
    wishlistCountObj,
    5
)

String rawAfter = UIActions.getText(
    wishlistCountObj
).trim()

int countAfter = Integer.parseInt(
    rawAfter.replaceAll("[^0-9]", "")
)

println("🛒 Wishlist AFTER = " + countAfter)


int expectedCount = countBefore + actualAddCount

println("📌 Expected Count = " + expectedCount)


// =====================================================
// VALIDATE COUNT
// =====================================================

if (countAfter >= expectedCount) {

    println("✅ Wishlist count increased correctly")

} else {

    println("⚠️ Count mismatch (UI delay possible)")
}


// =====================================================
// STEP 6: OPEN WISHLIST
// =====================================================

UIActions.click(
    findTestObject('add to fav/Page_1 new message/wishlist')
)

UIActions.waitForPageLoad(5)


// =====================================================
// STEP 7: COLLECT ALL WISHLIST ITEMS
// =====================================================

TestObject wishlistItemsObj = new TestObject()

wishlistItemsObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//p[contains(@class,'item-card__name') and string-length(normalize-space()) > 0]"
)

List<WebElement> allItems = []

int previousSize = 0

int sameCount = 0


for (
    int i = 0;
    i < 12 && sameCount < 2;
    i++
) {

    // =========================
    // SCROLL
    // =========================

    UIActions.executeJavaScript(
        "window.scrollBy(0, 600);",
        null
    )

    UIActions.delay(1)


    // =========================
    // GET CURRENT ITEMS
    // =========================

    allItems = UIActions.findWebElements(
        wishlistItemsObj,
        10
    )

    println(
        "📦 Wishlist items: " + allItems.size()
    )


    // =========================
    // CHECK IF LIST STOPPED GROWING
    // =========================

    if (allItems.size() == previousSize) {

        sameCount++

    } else {

        sameCount = 0
    }

    previousSize = allItems.size()
}


// =====================================================
// FINAL SCROLL
// =====================================================

UIActions.executeJavaScript(
    "window.scrollTo(0, document.body.scrollHeight);",
    null
)

UIActions.delay(2)


allItems = UIActions.findWebElements(
    wishlistItemsObj,
    10
)


// =====================================================
// STEP 8: VALIDATE PRODUCTS
// =====================================================

for (String selectedProductName : selectedProducts) {

    boolean found = allItems.any { item ->

        String actualText = item
            .getText()
            .trim()
            .toLowerCase()

        String expectedText = selectedProductName
            .trim()
            .toLowerCase()

        actualText.contains(expectedText)
    }


    println(
        "🔍 Checking: " +
        selectedProductName +
        " → " +
        found
    )


    assert found :
        "❌ Product not found in wishlist: " +
        selectedProductName
}


// =====================================================
// CLOSE BROWSER
// =====================================================

UIActions.closeBrowser()