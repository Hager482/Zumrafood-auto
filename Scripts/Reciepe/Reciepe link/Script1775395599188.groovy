import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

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
	
		feature: "Reciepe link ",
	
		story: "Reciepe link",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

////////////////////////////////////////////////////////
// STEP 1: OPEN BROWSER
////////////////////////////////////////////////////////

UIActions.openBrowser(
    "https://www.zumrafood.com/en/",
    "Open Browser"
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
    "Scroll To Recipes"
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

List<WebElement> recipes = UIActions.findWebElements(
    recipesObj,
    20
)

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
    "Recipe Count"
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
    "Wait Recipe Page"
)

UIActions.delay(
    3,
    "Wait After Opening Recipe"
)

////////////////////////////////////////////////////////
// STEP 6: CLICK VIEW MORE ON INSTAGRAM
////////////////////////////////////////////////////////

TestObject viewMoreBtn = new TestObject()
viewMoreBtn.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//span[contains(text(),'View more on Instagram')]"
)

UIActions.click(
    viewMoreBtn,
    "Click View More On Instagram"
)

////////////////////////////////////////////////////////
// STEP 7: SWITCH TO INSTAGRAM TAB
////////////////////////////////////////////////////////

UIActions.switchToWindowIndex(
    1,
    "Switch To Instagram Tab"
)

UIActions.waitForPageLoad(
    10,
    "Wait Instagram Page"
)

UIActions.waitForElementClickable(
    findTestObject('Receipe link/Page_Instagram/svg_Close'),
    20,
    "Wait Close Button"
)

UIActions.click(
    findTestObject('Receipe link/Page_Instagram/svg_Close'),
    "Close Instagram Popup"
)

UIActions.verifyMatch(
    UIActions.getUrl(
        "Get Instagram URL"
    ),
    ".*instagram.com/reel.*",
    true,
    "Verify Instagram URL"
)

UIActions.closeBrowser(
    "Close Browser"
)