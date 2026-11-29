import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import org.openqa.selenium.WebElement
import java.util.Random
import java.util.Arrays


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "Reciepe  ",
	
		feature: "add Reciepe to cart ",
	
		story: "add Reciepe to cart",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

////////////////////////////////////////////////////////
// STEP 1: OPEN BROWSER
////////////////////////////////////////////////////////

UIActions.openBrowser(
    "https://www.zumrafood.com/en/",
    "Open ZumraFood Website"
)

UIActions.waitForPageLoad(
    30,
    "Wait For Home Page"
)

UIActions.delay(
    3,
    "Initial Delay"
)

////////////////////////////////////////////////////////
// STEP 2: SCROLL TO RECIPES
////////////////////////////////////////////////////////

TestObject recipeTitle = new TestObject()
recipeTitle.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//h4[contains(text(),'Recipes')]"
)

UIActions.scrollToElement(
    recipeTitle,
    10,
    "Scroll To Recipes Section"
)

UIActions.delay(
    3,
    "Wait After Scroll"
)

////////////////////////////////////////////////////////
// STEP 3: GET RECIPES
////////////////////////////////////////////////////////

TestObject recipesObj = new TestObject()
recipesObj.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'recipes')]//div[contains(@class,'swiper-slide') and not(contains(@class,'swiper-slide-duplicate'))]//a"
)

List<WebElement> recipes =
    UIActions.findWebElements(recipesObj, 20)

////////////////////////////////////////////////////////
// STEP 4: FILTER VISIBLE RECIPES
////////////////////////////////////////////////////////

List<WebElement> visible = new ArrayList<>()

for (WebElement el : recipes) {

    if (el.isDisplayed() && el.isEnabled()) {

        visible.add(el)

    }

}

int size = visible.size()

UIActions.comment(
    "Visible recipes: ${size}",
    "Recipes Count"
)

if (size == 0) {

    UIActions.takeScreenshot(
        "No Recipes Found"
    )

    assert false : "No visible recipes found"

}

////////////////////////////////////////////////////////
// STEP 5: CLICK RANDOM RECIPE
////////////////////////////////////////////////////////

int index = new Random().nextInt(size)

UIActions.executeJavaScript(
    "arguments[0].click();",
    Arrays.asList(visible.get(index)),
    "Click Random Recipe"
)

UIActions.waitForPageLoad(
    20,
    "Wait Recipe Details"
)

UIActions.delay(
    3,
    "Wait Recipe Page"
)

////////////////////////////////////////////////////////
// STEP 6: ADD TO CART
////////////////////////////////////////////////////////

TestObject addToCart = new TestObject()
addToCart.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[contains(@class,'v-btn__content') and normalize-space()='Add Recipe to cart']"
)

UIActions.waitForElementPresent(
    addToCart,
    10,
    "Wait Add Recipe To Cart"
)

UIActions.scrollToElement(
    addToCart,
    10,
    "Scroll To Add Recipe To Cart"
)


UIActions.waitForElementVisible(
    addToCart,
    10,
    "Verify Add Recipe To Cart Visible"
)

UIActions.click(
    addToCart,
    "Click Add Recipe To Cart"
)

////////////////////////////////////////////////////////
// STEP 7: VERIFY SUCCESS
////////////////////////////////////////////////////////

UIActions.verifyTextPresent(
    "All items added successfully",
    false,
    "Verify Success Message"
)

////////////////////////////////////////////////////////
// STEP 8: OPEN CART
////////////////////////////////////////////////////////

TestObject cartIcon = new TestObject()
cartIcon.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//img[contains(@src,'cart')]"
)

UIActions.click(
    cartIcon,
    "Open Cart"
)

UIActions.delay(
    2,
    "Wait Cart"
)

////////////////////////////////////////////////////////
// STEP 9: VERIFY CART
////////////////////////////////////////////////////////

UIActions.verifyTextPresent(
    "Order Items",
    false,
    "Verify Cart"
)

UIActions.comment(
    "Test Passed: Recipe added to cart successfully",
    "Test Result"
)

UIActions.closeBrowser(
    "Close Browser"
)