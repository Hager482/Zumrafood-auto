
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import java.util.Arrays

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "pts dec by redeem",
	
		story: "pts dec by redeem",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)



// ======================================================
// OPEN WEBSITE
// ======================================================
UIActions.openBrowser(
	'',
	"Open Browser"
)

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en/',
	"Open ZumraFood Website"
)


// ======================================================
// COOKIES
// ======================================================
UIActions.loadCookies(
	"cookies.data",
	"Load Saved Cookies"
)

UIActions.refresh(
	"Refresh Page After Loading Cookies"
)

UIActions.comment(
	"===== TEST STARTED =====",
	"Test Started"
)


// ======================================================
// OPEN PROFILE
// ======================================================
UIActions.click(
	findTestObject('add to fav/Page_1 new message/span_Welcome'),
	"Open Profile Menu"
)

UIActions.waitForPageLoad(
	10,
	"Wait For Profile Page"
)

UIActions.delay(
	3,
	"Wait For Profile Page"
)

UIActions.verifyMatch(
	UIActions.getUrl(),
	".*my-account/details/account-details.*",
	true,
	"Verify Account Details URL"
)


// ======================================================
// ZUMRA TAB
// ======================================================
TestObject zumraTab = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//span[normalize-space()='Zumra Points']/ancestor::div[contains(@class,'profile-tabs__tab')]"
)

UIActions.click(
	zumraTab,
	"Open Zumra Points Tab"
)

UIActions.delay(
	2,
	"Wait For Zumra Points Tab"
)


// ======================================================
// SAFE PARSER
// ======================================================
int safeParse(String text) {

	if (text == null) {
		return 0
	}

	String c = text.replaceAll("[^0-9]", "")

	return (c?.trim()) ? c.toInteger() : 0
}


// ======================================================
// USER POINTS
// ======================================================
TestObject userPtsObj = new TestObject().addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//span[contains(text(),'Zumra Points')]/following-sibling::span)[2]"
)

String raw = ""

for (int i = 0; i < 10; i++) {

	raw = UIActions.getText(
		userPtsObj,
		"Get User Points - Attempt " + (i + 1)
	)

	if (raw != null && raw.replaceAll("[^0-9]", "").length() > 0) {
		break
	}

	UIActions.delay(
		1,
		"Wait For User Points"
	)
}

int userPoints = safeParse(raw)

UIActions.log(
	"USER POINTS = " + userPoints,
	"Log User Points"
)


// ======================================================
// TABS
// ======================================================
List tabs = [
	'Redeem Vouchers',
	'Send to Wallet',
	'Redeem Products'
]

for (String tab : tabs) {

	UIActions.comment(
		"===== TAB: " + tab + " =====",
		"Open " + tab + " Tab"
	)

	TestObject tabObj = new TestObject().addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//div[@role='tab' and normalize-space()='" + tab + "']"
	)

	UIActions.click(
		tabObj,
		"Open " + tab + " Tab"
	)

	UIActions.delay(
		2,
		"Wait For " + tab + " Tab"
	)


	// ==================================================
	// CARDS
	// ==================================================
	TestObject cardsObj = new TestObject().addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//div[contains(@class,'v-list-item__content')][.//div[contains(.,'points')]]"
	)


	// ==================================================
	// GET ENABLED REDEEM BUTTONS
	// ==================================================
	TestObject redeemButtonsObj = new TestObject().addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//div[contains(@class,'v-window-item--active')]//button[.//span[normalize-space()='Redeem']]"
	)

	List<WebElement> buttons = UIActions.findWebElements(
		redeemButtonsObj,
		10
	)

	WebElement targetBtn = null


	for (WebElement btn : buttons) {

		String cls = btn.getAttribute("class")
		String disabled = btn.getAttribute("disabled")

		boolean isDisabled =
			disabled != null ||
			(cls != null && cls.contains("v-btn--disabled"))

		UIActions.comment(
			"BUTTON STATE = " +
			(isDisabled ? "DISABLED" : "ENABLED"),
			"Check Redeem Button State"
		)

		if (!isDisabled && btn.isDisplayed()) {

			targetBtn = btn
			break
		}
	}


	// ==================================================
	// NO ENABLED BUTTON
	// ==================================================
	if (targetBtn == null) {

		UIActions.comment(
			"ALL ITEMS DIMMED → SKIP TAB",
			"Skip " + tab + " Tab"
		)

		continue
	}


	// ==================================================
	// BEFORE POINTS
	// ==================================================
	String beforeRaw = UIActions.getText(
		userPtsObj,
		"Get Points Before Redemption"
	)

	int beforePts = safeParse(beforeRaw)

	UIActions.log(
		"BEFORE POINTS = " + beforePts,
		"Log Points Before Redemption"
	)


	// ==================================================
	// REDEEM POINTS ONLY
	// ==================================================
	WebElement parentCard = targetBtn.findElement(
		By.xpath("./ancestor::div[contains(@class,'v-list-item')]")
	)

	String redeemText = parentCard.findElement(
		By.xpath(".//div[contains(text(),'points')]")
	).getText()

	int redeemPts = safeParse(redeemText)

	UIActions.log(
		"REDEEM POINTS = " + redeemPts,
		"Log Redeem Points"
	)


	// ==================================================
	// SCROLL + CLICK REDEEM
	// ==================================================
	UIActions.executeJavaScript(
		"arguments[0].scrollIntoView({block:'center'});",
		Arrays.asList(targetBtn),
		"Scroll To Redeem Button"
	)

	UIActions.delay(
		1,
		"Wait Before Redeem"
	)

	UIActions.executeJavaScript(
		"arguments[0].click();",
		Arrays.asList(targetBtn),
		"Click Redeem Button"
	)


	// ==================================================
	// CONFIRM
	// ==================================================
	TestObject confirmBtn = new TestObject().addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//button[.//span[normalize-space()='Confirm']]"
	)

	UIActions.waitForElementVisible(
		confirmBtn,
		10,
		"Wait For Confirm Button"
	)

	UIActions.scrollToElement(
		confirmBtn,
		3,
		"Scroll To Confirm Button"
	)

	UIActions.click(
		confirmBtn,
		"Confirm Redemption"
	)

	UIActions.delay(
		3,
		"Wait After Redemption"
	)


	// ==================================================
	// AFTER POINTS
	// ==================================================
	String afterRaw = UIActions.getText(
		userPtsObj,
		"Get Points After Redemption"
	)

	int afterPts = safeParse(afterRaw)

	UIActions.log(
		"AFTER POINTS = " + afterPts,
		"Log Points After Redemption"
	)


	// ==================================================
	// EXPECTED
	// ==================================================
	int expected = beforePts - redeemPts

	UIActions.log(
		"EXPECTED POINTS = " + expected,
		"Log Expected Points"
	)


	// ==================================================
	// VALIDATION
	// ==================================================
	UIActions.verifyEqual(
		afterPts,
		expected,
		"Verify Points After Redemption"
	)

	redeemed = true

	break
}

UIActions.closeBrowser(
	"Close Browser"
)

