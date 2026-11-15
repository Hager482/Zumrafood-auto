
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject

import org.openqa.selenium.WebElement
import org.openqa.selenium.By

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "redeemed products tab ",
	
		story: "redeemed products tab",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


// =====================================================
// SAFE PARSER
// =====================================================
int safeParse(String text) {

	if (text == null) {
		return 0
	}

	String c = text.replaceAll("[^0-9]", "")

	return c ? c.toInteger() : 0
}


// =====================================================
// OPEN APP
// =====================================================
UIActions.openBrowser(
	'',
	"Open Browser"
)

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en/',
	"Open ZumraFood Website"
)

UIActions.waitForPageLoad(
	10,
	"Wait For ZumraFood Page"
)


// =====================================================
// COOKIES
// =====================================================
UIActions.loadCookies(
	"cookies.data",
	"Load Authentication Cookies"
)

UIActions.refresh(
	"Refresh Page After Loading Cookies"
)

UIActions.comment(
	"TEST STARTED",
	"Test Start"
)


// =====================================================
// PROFILE
// =====================================================
UIActions.click(
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
	"Open User Profile"
)

UIActions.delay(
	3,
	"Wait For User Profile"
)


// =====================================================
// ZUMRA POINTS TAB
// =====================================================
TestObject zumraTab = new TestObject()

zumraTab.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//span[normalize-space()='Zumra Points']/ancestor::div[contains(@class,'profile-tabs__tab')]"
)

UIActions.waitForElementClickable(
	zumraTab,
	10,
	"Wait For Zumra Points Tab"
)

UIActions.click(
	zumraTab,
	"Open Zumra Points Tab"
)

UIActions.delay(
	3,
	"Wait For Zumra Points"
)


// =====================================================
// USER POINTS
// =====================================================
TestObject userPtsObj = new TestObject()

userPtsObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//span[contains(text(),'Zumra Points')]/following-sibling::span)[2]"
)

int userPoints =
	safeParse(
		UIActions.getText(
			userPtsObj,
			"Get User Points"
		)
	)

UIActions.comment(
		"USER POINTS = " + userPoints,
		"User Points"
)


// =====================================================
// OPEN REDEEM PRODUCTS TAB
// =====================================================
TestObject redeemTab = new TestObject()

redeemTab.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[@role='tab' and normalize-space()='Redeem Products']"
)

UIActions.waitForElementClickable(
	redeemTab,
	10,
	"Wait For Redeem Products Tab"
)

UIActions.click(
	redeemTab,
	"Open Redeem Products Tab"
)

UIActions.delay(
	4,
	"Wait For Redeem Products"
)


// =====================================================
// ACTIVE PANEL
// =====================================================
TestObject activePanel = new TestObject()

activePanel.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[contains(@class,'v-window-item--active')]"
)

UIActions.waitForElementVisible(
	activePanel,
	10,
	"Wait For Active Redeem Products Panel"
)


// =====================================================
// CARDS
// =====================================================
TestObject cardsObj = new TestObject()

cardsObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//div[contains(@class,'v-window-item--active')]//div[contains(@class,'v-list-item')]"
)

List<WebElement> cards =
	UIActions.findWebElements(
		cardsObj,
		10
	)

UIActions.comment(
		"CARDS FOUND = " + cards.size(),
		"Redeem Product Cards"
)


WebElement targetBtn = null
WebElement targetCard = null

int redeemPts = 0


// =====================================================
// FIND BEST CARD
// =====================================================
for (WebElement card : cards) {

	try {

		WebElement btn =
			card.findElement(
				By.xpath(
					".//button[.//span[normalize-space()='Redeem']]"
				)
			)

		if (!btn.isDisplayed()) {
			continue
		}

		String cls =
			btn.getAttribute("class")

		if (
			cls != null &&
			cls.contains("v-btn--disabled")
		) {
			continue
		}


		String ptsText =
			card.findElement(
				By.xpath(
					".//div[contains(@class,'v-list-item__subtitle')]"
				)
			).getText()


		int pts =
			safeParse(ptsText)


		if (
			pts > 0 &&
			userPoints >= pts
		) {

			if (
				targetBtn == null ||
				pts > redeemPts
			) {

				targetBtn = btn
				targetCard = card
				redeemPts = pts
			}
		}

	} catch (Exception e) {

		UIActions.comment(
			"SKIP CARD",
			"Skip Invalid Redeem Card"
		)
	}
}


// =====================================================
// NO REDEEMABLE PRODUCT
// =====================================================
if (targetBtn == null) {

	UIActions.comment(
		"NO REDEEMABLE PRODUCT FOUND",
		"No Redeemable Product"
	)

	UIActions.closeBrowser(
		"Close Browser"
	)

	return
}


UIActions.comment(
	"SELECTED POINTS = " + redeemPts,
	"Selected Product Points"
)


// =====================================================
// PRODUCT INFO
// =====================================================
String productName = ""

try {

	productName =
		targetCard.findElement(
			By.xpath(
				".//p[contains(@class,'item-card__name')] | " +
				".//div[contains(@class,'v-list-item__title')]"
			)
		).getText().trim()

} catch (Exception e) {

	productName =
		targetCard.getText().trim()
}


UIActions.comment(
	"SELECTED PRODUCT = " + productName,
	"Selected Product"
)


// =====================================================
// BEFORE POINTS
// =====================================================
int beforePts =
	safeParse(
		UIActions.getText(
			userPtsObj,
			"Get Points Before Redemption"
		)
	)


// =====================================================
// SCROLL TO REDEEM BUTTON
// =====================================================
UIActions.executeJavaScript(
	"arguments[0].scrollIntoView({block:'center'});",
	[targetBtn],
	"Scroll To Redeem Button"
)

UIActions.delay(
	1,
	"Wait Before Redeem"
)


// =====================================================
// CLICK REDEEM
// =====================================================
try {

	targetBtn.click()

} catch (Exception e) {

	UIActions.executeJavaScript(
		"arguments[0].click();",
		[targetBtn],
		"JavaScript Click Redeem Button"
	)
}

UIActions.comment(
	"REDEEM CLICKED",
	"Redeem Product"
)


// =====================================================
// CONFIRM
// =====================================================
TestObject confirmBtn = new TestObject()

confirmBtn.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//button[.//span[contains(normalize-space(),'Confirm')]]"
)

UIActions.waitForElementClickable(
	confirmBtn,
	15,
	"Wait For Confirm Button"
)

UIActions.click(
	confirmBtn,
	"Confirm Product Redemption"
)

UIActions.delay(
	5,
	"Wait After Redemption"
)


// =====================================================
// AFTER POINTS
// =====================================================
int afterPts =
	safeParse(
		UIActions.getText(
			userPtsObj,
			"Get Points After Redemption"
		)
	)

UIActions.comment(
		"BEFORE = " + beforePts,
		"Points Validation"
)

UIActions.comment(
		"AFTER = " + afterPts,
		"Points Validation"
)


// =====================================================
// VERIFY POINTS
// =====================================================
UIActions.verifyEqual(
	afterPts,
	beforePts - redeemPts,
	"Verify Points Deducted After Redemption"
)


// =====================================================
// OPEN REDEEMED PRODUCTS TAB
// =====================================================
TestObject redeemedTab = new TestObject()

redeemedTab.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//button[.//span[normalize-space()='Redeemed Products']])[last()]"
)

UIActions.waitForElementClickable(
	redeemedTab,
	10,
	"Wait For Redeemed Products Tab"
)

UIActions.click(
	redeemedTab,
	"Open Redeemed Products Tab"
)

UIActions.delay(
	4,
	"Wait For Redeemed Products"
)


// =====================================================
// GET REDEEMED CARDS
// =====================================================
// Selenium is intentionally used here because the test
// needs to inspect multiple dynamic WebElements.
def driver =
	com.kms.katalon.core.webui.driver.DriverFactory.getWebDriver()


List<WebElement> redeemedCards =
	driver.findElements(
		By.xpath(
			"//div[contains(@class,'v-window-item--active')]" +
			"//div[contains(@class,'item-card')]"
		)
	)


UIActions.comment(
		"REDEEMED CARDS FOUND = " + redeemedCards.size(),
		"Redeemed Products"
)


boolean found = false
String matched = ""


// =====================================================
// FIND REDEEMED PRODUCT
// =====================================================
for (WebElement card : redeemedCards) {

	String text = ""

	try {

		WebElement nameEl =
			card.findElement(
				By.xpath(
					".//p[contains(@class,'item-card__name')]"
				)
			)

		text =
			nameEl.getAttribute("textContent")

	} catch (Exception e1) {

		text =
			card.getAttribute("textContent")
	}


	if (text == null) {
		continue
	}


	String actualKey =
		text
			.toLowerCase()
			.replaceAll("\\.\\.\\.", "")
			.replaceAll("[^a-z0-9 ]", " ")
			.replaceAll("\\s+", " ")
			.trim()


	String expectedKey =
		productName
			.toLowerCase()
			.replaceAll("[^a-z0-9 ]", " ")
			.replaceAll("\\s+", " ")
			.trim()


	UIActions.comment(
		"ACTUAL   = " + actualKey,
		"Compare Redeemed Product"
	)

	UIActions.comment(
		"EXPECTED = " + expectedKey,
		"Compare Redeemed Product"
	)


	String searchKey =
		expectedKey.substring(
			0,
			Math.min(
				10,
				expectedKey.length()
			)
		)


	if (
		actualKey.contains(searchKey)
	) {

		found = true

		matched = actualKey

		break
	}
}


// =====================================================
// FINAL ASSERTION
// =====================================================
assert found :
	"Redeemed product NOT found. Check DOM or lazy loading issue."


UIActions.comment(
	"MATCHED = " + matched,
	"Redeemed Product Verification"
)

UIActions.comment(
	"✓ REDEEMED PRODUCT VERIFIED SUCCESSFULLY",
	"Test Result"
)

UIActions.closeBrowser(
	"Close Browser"
)
