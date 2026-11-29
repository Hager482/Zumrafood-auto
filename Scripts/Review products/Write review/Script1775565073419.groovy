import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import org.openqa.selenium.WebElement
import java.util.Random

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "review products  ",
	
		feature: "write review ",
	
		story: "write review",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

// =====================
// OPEN BROWSER
// =====================
UIActions.openBrowser(
    "https://www.zumrafood.com/en/",
    "Open ZumraFood Website"
)

/// ===============================
// Cookies
// ===============================
UIActions.loadCookies(
	"cookies.data",
	"Load Cookies"
)

UIActions.refresh(
	"Refresh Page"
)

UIActions.waitForPageLoad(
	20,
	"Wait For Page Load"
)

/*UIActions.verifyMatch(
    UIActions.getText(
        findTestObject('product review/Page_1 new message/span_Menu Categories'),
        "Get Menu Categories Text"
    ),
    ".*Menu Categories.*",
    true,
    "Verify Home Page"
)
*/
// =====================
// OPEN RANDOM PRODUCT
// =====================
TestObject productsObj =
    findTestObject('product review/Page_Zumra - The Republic of Asian Ingredients/products')

List<WebElement> products =
    UIActions.findWebElements(productsObj, 10)

assert products.size() > 0 : "No products found"

int randomIndex = new Random().nextInt(products.size())

UIActions.comment(
    "Clicking product index: " + randomIndex,
    "Select Random Product"
)

// Selenium click (acceptable because it's a WebElement)
products.get(randomIndex).click()

// =====================
// OPEN REVIEW SECTION
// =====================
TestObject reviewBtn =
    findTestObject('Object Repository/product review/Page_1 new message/div_Review')

UIActions.waitForElementClickable(
    reviewBtn,
    10,
    "Wait For Review Button"
)

UIActions.click(
    reviewBtn,
    "Open Review Section"
)

UIActions.click(
    findTestObject('product review/Page_1 new message/path_path'),
    "Select Rating"
)

// =====================
// WRITE REVIEW
// =====================
TestObject reviewBox =
    findTestObject('Object Repository/product review/Page_Login  Zumra - The Republic of Asian I_bb4b1d/textarea_Review')

UIActions.waitForElementVisible(
    reviewBox,
    10,
    "Wait For Review Textbox"
)

UIActions.setText(
    reviewBox,
    "Very nice product, totally recommended -",
    "Enter Review"
)

// =====================
// SUBMIT REVIEW
// =====================
TestObject submitBtn =
    findTestObject('product review/Page_1 new message/button_Submit')

UIActions.waitForElementClickable(
    submitBtn,
    10,
    "Wait For Submit Button"
)

UIActions.click(
    submitBtn,
    "Submit Review"
)

// =====================
// VERIFY SUCCESS
// =====================
TestObject successMsg =
    findTestObject('product review/Page_1 new message/span_Your review is submitted and waiting modera')

UIActions.waitForElementVisible(
    successMsg,
    10,
    "Wait For Success Message"
)

UIActions.verifyMatch(
    UIActions.getText(
        successMsg,
        "Get Success Message"
    ),
    "Your review is submitted and waiting moderators approve\\.",
    true,
    "Verify Review Submitted"
)

UIActions.comment(
    "Review submitted successfully",
    "Log Success"
)

UIActions.closeBrowser(
    "Close Browser"
)