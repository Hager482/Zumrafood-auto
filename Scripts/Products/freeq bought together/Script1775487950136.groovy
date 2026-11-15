import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import java.util.Random

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "products  ",
	
		feature: "freq bought together ",
	
		story: "freq bought together",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

UIActions.openBrowser(
	"https://www.zumrafood.com/en/",
	"Open ZumraFood Website"
)

UIActions.delay(
	5,
	"Wait For Home Page"
)

Random rand = new Random()

// ===== BEFORE COUNT =====
String beforeText = UIActions.getText(
	findTestObject('Cart count/Page_1 new message/a_4'),
	"Get Cart Count Before"
).trim()

int before = beforeText.isInteger() ? beforeText.toInteger() : 0

UIActions.comment(
	"Cart BEFORE = ${before}",
	"Log Cart Before"
)

// =========================
// PRODUCT LOCATOR
// =========================
TestObject productsObj = new TestObject()
productsObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//a[contains(@href,'/product/')]"
)

boolean found = false
int clicked = 0
int attempts = 0
int maxAttempts = 10

// =========================
// MAIN LOOP
// =========================
while (!found && attempts < maxAttempts) {

	List<WebElement> products = UIActions.findWebElements(
		productsObj,
		10
	)

	if (products.size() == 0)
		break

	WebElement productLink = products.get(
		rand.nextInt(products.size())
	)

	attempts++

	UIActions.executeJavaScript(
		"arguments[0].scrollIntoView(true);",
		[productLink],
		"Scroll To Product"
	)

	UIActions.delay(
		1,
		"Wait After Scroll"
	)

	WebElement productCard = productLink.findElement(
		By.xpath("./ancestor::*[contains(@class,'product')]")
	)

	String text = productCard.getText().toLowerCase()

	if (text.contains("notify") ||
		text.contains("limited") ||
		text.contains("out of stock")) {

		UIActions.comment(
			"Skipping unavailable product",
			"Skip Product"
		)

		continue
	}

	UIActions.executeJavaScript(
		"arguments[0].click();",
		[productLink],
		"Open Product"
	)

	UIActions.delay(
		4,
		"Wait Product Page"
	)

	// =========================
	// CHECK FBT EXISTS
	// =========================
	TestObject fbtHeader = new TestObject()
	fbtHeader.addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//h3[contains(.,'Frequently bought together')]"
	)

	if (!UIActions.verifyElementPresent(
		fbtHeader,
		5,
		"Verify Frequently Bought Together"
	)) {

		UIActions.comment(
			"No Frequently Bought Together section",
			"FBT Not Found"
		)

		UIActions.back(
			"Back To Home"
		)

		UIActions.delay(
			2,
			"Wait After Back"
		)

		continue
	}

	found = true

	// =========================
	// GET FBT CARDS
	// =========================
	TestObject cardsObj = new TestObject()
	cardsObj.addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//div[contains(@class,'fbt__card')]"
	)

	List<WebElement> cards = UIActions.findWebElements(
		cardsObj,
		10
	)

	UIActions.comment(
		"FBT cards found: ${cards.size()}",
		"Log FBT Cards"
	)

	clicked = 0

	// =========================
	// SELECT 2 ITEMS
	// =========================
	for (int i = 1; i < cards.size(); i++) {

		if (clicked == 2)
			break

		WebElement card = cards.get(i)

		UIActions.executeJavaScript(
			"arguments[0].scrollIntoView({block:'center'});",
			[card],
			"Scroll To FBT Card"
		)

		UIActions.delay(
			2,
			"Wait After Scroll"
		)

		List<WebElement> icons = card.findElements(
			By.cssSelector(".fbt__card-footer")
		)

		if (icons.size() > 0) {

			UIActions.executeJavaScript(
				"arguments[0].click();",
				[icons.get(0)],
				"Select FBT Item"
			)

			UIActions.delay(
				2,
				"Wait After Select"
			)

			UIActions.comment(
				"Selected FBT item index: ${i}",
				"Log Selected Item"
			)

			clicked++

		} else {

			UIActions.comment(
				"No selectable icon in card index: ${i}",
				"Log Missing Icon"
			)
		}
	}

	// =========================
	// ADD TO CART
	// =========================
	TestObject addToCart = new TestObject()
	addToCart.addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//div[contains(@class,'mt-10')]//button"
	)

	UIActions.click(
		addToCart,
		"Click Add To Cart"
	)

	UIActions.delay(
		5,
		"Wait After Add To Cart"
	)

	UIActions.comment(
		"FBT flow completed",
		"Log Completion"
	)

	// ===== AFTER COUNT =====
	String afterText = UIActions.getText(
		findTestObject('Cart count/Page_1 new message/a_4'),
		"Get Cart Count After"
	).trim()

	int after = afterText.isInteger() ? afterText.toInteger() : 0

	UIActions.comment(
		"Cart AFTER = ${after}",
		"Log Cart After"
	)

	int itemsToAdd = 1 + clicked

	UIActions.verifyEqual(
		after,
		before + itemsToAdd,
		"Verify Cart Count"
	)

	UIActions.comment(
		"Cart count verified successfully",
		"Verification Passed"
	)

	UIActions.closeBrowser(
		"Close Browser"
	)
}