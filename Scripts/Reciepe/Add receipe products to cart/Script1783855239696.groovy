import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import org.openqa.selenium.WebElement
import java.util.Random

////////////////////////////////////////////////////////
// STEP 1: OPEN BROWSER (FIX FOR YOUR ERROR)
////////////////////////////////////////////////////////

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://www.zumrafood.com/en/')
WebUI.waitForPageLoad(30)
WebUI.delay(3)

////////////////////////////////////////////////////////
// STEP 2: SCROLL TO RECIPES
////////////////////////////////////////////////////////

TestObject recipeTitle = new TestObject()
recipeTitle.addProperty("xpath", ConditionType.EQUALS,
"//h4[contains(text(),'Recipes')]")

WebUI.scrollToElement(recipeTitle, 10)
WebUI.delay(3)

////////////////////////////////////////////////////////
// STEP 3: GET RECIPES FROM SWIPER (FIXED XPATH)
////////////////////////////////////////////////////////

TestObject recipesObj = new TestObject()
recipesObj.addProperty("xpath", ConditionType.EQUALS,
"//div[contains(@class,'recipes')]//div[contains(@class,'swiper-slide') and not(contains(@class,'swiper-slide-duplicate'))]//a")

List<WebElement> recipes = WebUI.findWebElements(recipesObj, 20)

////////////////////////////////////////////////////////
// STEP 4: FILTER VISIBLE RECIPES ONLY
////////////////////////////////////////////////////////

List<WebElement> visible = new ArrayList()

for (WebElement el : recipes) {
    if (el.isDisplayed() && el.isEnabled()) {
        visible.add(el)
    }
}

int size = visible.size()
println "Visible recipes: " + size

if (size == 0) {
    WebUI.takeScreenshot()
    assert false : "No visible recipes found"
}

////////////////////////////////////////////////////////
// STEP 5: CLICK RANDOM RECIPE (SAFE CLICK)
////////////////////////////////////////////////////////

int index = new Random().nextInt(size)

WebUI.executeJavaScript("arguments[0].click();", Arrays.asList(visible.get(index)))

WebUI.waitForPageLoad(20)
WebUI.delay(3)

////////////////////////////////////////////////////////
// STEP 6: ADD TO CART
////////////////////////////////////////////////////////

TestObject addToCart = new TestObject()
addToCart.addProperty("xpath", ConditionType.EQUALS,
"//span[contains(text(),'Add Recipe to cart')]")

WebUI.waitForElementClickable(addToCart, 20)
WebUI.click(addToCart)

////////////////////////////////////////////////////////
// STEP 7: VERIFY SUCCESS
////////////////////////////////////////////////////////

WebUI.verifyTextPresent("All items added successfully", false)

////////////////////////////////////////////////////////
// STEP 8: OPEN CART
////////////////////////////////////////////////////////

TestObject cartIcon = new TestObject()
cartIcon.addProperty("xpath", ConditionType.EQUALS,
"//img[contains(@src,'cart')]")

WebUI.click(cartIcon)

WebUI.delay(2)

////////////////////////////////////////////////////////
// STEP 9: VERIFY CART UPDATED
////////////////////////////////////////////////////////

WebUI.verifyTextPresent("Order Items", false)

println "Test Passed: Recipe added to cart successfully"

WebUI.closeBrowser()