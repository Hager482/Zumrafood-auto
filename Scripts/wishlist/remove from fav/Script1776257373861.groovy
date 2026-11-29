import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import framework.ReportMetadata

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.driver.DriverFactory

import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.WebDriverWait
import org.openqa.selenium.support.ui.ExpectedConditions

import java.time.Duration
import java.util.Arrays

// =====================================================
// STEP 0: SET TEST REPORT METADATA
// =====================================================
ReportMetadata.set(
    module: "wishlist",
    feature: "remove from fav",
    story: "remove from fav",
    priority: "med",
    severity: "med"
)

// =====================================================
// STEP 1: OPEN BROWSER & INITIALIZE DRIVER / WAIT
// =====================================================
UIActions.openBrowser("https://www.zumrafood.com/en", "Open ZumraFood Website")
UIActions.waitForPageLoad(15)

// Retrieve the active WebDriver instance and create an explicit wait
WebDriver driver = DriverFactory.getWebDriver()
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15))

// =====================================================
// STEP 2: LOAD SAVED SESSION COOKIES
// =====================================================
File cookieFile = new File("cookies.data")

if (cookieFile.exists()) {
    cookieFile.withObjectInputStream { stream ->
        stream.readObject().each { cookie ->
            try {
                // Inject each saved cookie into the current browser session
                driver.manage().addCookie(cookie)
            } catch (Exception e) {
                println("Skipping invalid or mismatched cookie: ${e.message}")
            }
        }
    }
    println("Cookies loaded successfully")

    // Refresh the page so the website recognizes the authenticated session
    UIActions.refresh()
    UIActions.waitForPageLoad(15)
}

// =====================================================
// STEP 3: CHECK WISHLIST COUNT BEFORE REMOVAL
// =====================================================
TestObject wishlistCountObj = new TestObject("wishlistCount")
wishlistCountObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[normalize-space()='Wishlist']/ancestor::div[contains(@class,'profile-tabs__tab')]//span[contains(@class,'font-13')]"
)

// Open the user profile/welcome menu to reveal the Wishlist tab counter
UIActions.click(findTestObject('add to fav/Page_1 new message/span_Welcome'))
UIActions.waitForElementVisible(wishlistCountObj, 10)

// Extract digits from the wishlist badge text and convert to integer
int countBefore = UIActions.getText(wishlistCountObj).replaceAll("[^0-9]", "").toInteger()
println("Wishlist count BEFORE removal: " + countBefore)

// Ensure at least one item exists in the wishlist before attempting removal
assert countBefore > 0 : "No items in wishlist to remove"

// =====================================================
// STEP 4: NAVIGATE TO HOME PAGE
// =====================================================
UIActions.click(findTestObject('add to fav/Page_Login  Zumra - The Republic of Asian I_bb4b1d/home'))
UIActions.waitForPageLoad(10)

// =====================================================
// STEP 5: SCROLL TO FIND & REMOVE FIRST FAVOURITED ITEM
// =====================================================
// Locator matching the first product card that already has a 'Remove Item' heart button
By favouriteButtonLocator = By.xpath(
    "(//div[contains(@class,'item-card')]//button[@aria-label='Remove Item'])[1]"
)

List<WebElement> foundButtons = []
int maxScrolls = 8

// Scroll down progressively in case favourited items are below the fold or lazy-loaded
for (int i = 0; i < maxScrolls; i++) {
    foundButtons = driver.findElements(favouriteButtonLocator)
    if (foundButtons.size() > 0) {
        break
    }
    UIActions.executeJavaScript("window.scrollBy(0, 600);", null)
    UIActions.delay(1)
}

assert foundButtons.size() > 0 : "No favourited item found on Home page after scrolling ${maxScrolls} times"

WebElement removeButton = foundButtons[0]

// Center the first favourited product in the viewport so it is clearly visible
UIActions.executeJavaScript(
    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});",
    Arrays.asList(removeButton)
)
UIActions.delay(1)

// Nudge upward slightly so a sticky top navigation bar does not cover the button
UIActions.executeJavaScript("window.scrollBy(0, -120);", null)
UIActions.delay(1)

// Wait until the button is interactable, then click to remove from wishlist
wait.until(ExpectedConditions.elementToBeClickable(favouriteButtonLocator))
UIActions.executeJavaScript(
    "arguments[0].click();",
    Arrays.asList(removeButton)
)
println("Clicked 'Remove Item' on the first favourited product")

// Short pause to allow the backend API call to update the wishlist state
UIActions.delay(2)

// =====================================================
// STEP 6: REOPEN PROFILE & VERIFY COUNT DECREASED
// =====================================================
UIActions.click(findTestObject('add to fav/Page_1 new message/span_Welcome'))
UIActions.waitForElementVisible(wishlistCountObj, 10)

int expectedAfter = countBefore - 1

// Poll until the UI counter updates to reflect the removed item
wait.until {
    String currentText = UIActions.getText(wishlistCountObj)
    String digits = currentText.replaceAll("[^0-9]", "")
    digits && digits.toInteger() == expectedAfter
}

int countAfter = UIActions.getText(wishlistCountObj).replaceAll("[^0-9]", "").toInteger()
println("Wishlist count AFTER removal: " + countAfter)

// Final assertion confirming the wishlist count dropped by exactly 1
assert countAfter == expectedAfter :
    "Wishlist count did not decrease as expected. Before: ${countBefore}, After: ${countAfter}"

println("Test Passed: Product removed from favourites successfully")

// =====================================================
// STEP 7: CLOSE BROWSER
// =====================================================
UIActions.closeBrowser()