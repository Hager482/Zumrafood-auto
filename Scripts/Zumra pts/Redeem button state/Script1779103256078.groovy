
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import org.openqa.selenium.WebElement
import java.util.Arrays

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "zumra pts  ",
	
		feature: "redeeem button state",
	
		story: "redeeem button state",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)


// =====================================================
// OPEN WEBSITE
// =====================================================
UIActions.openBrowser(
	'',
	"Open Browser"
)

UIActions.navigateToUrl(
	'https://www.zumrafood.com/en/',
	"Open ZumraFood Website"
)


// =====================================================
// COOKIES
// =====================================================
UIActions.loadCookies(
	"cookies.data",
	"Load Saved Cookies"
)

UIActions.refresh(
	"Refresh Page After Loading Cookies"
)


// =====================================================
// OPEN PROFILE
// =====================================================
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


// =====================================================
// ZUMRA TAB
// =====================================================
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


// =====================================================
// SAFE PARSER
// =====================================================
int safeParse(String text) {

	if (text == null) {
		return 0
	}

	String cleaned = text.replaceAll("[^0-9]", "")

	if (cleaned == null || cleaned.trim().isEmpty()) {
		return 0
	}

	try {

		return cleaned.toBigInteger().intValue()

	} catch (Exception e) {

		UIActions.comment(
			"FAILED TO PARSE: " + text,
			"Parse Points Failed"
		)

		return 0
	}
}


// =====================================================
// USER POINTS
// =====================================================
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


// =====================================================
// TABS
// =====================================================
List tabs = [
	'Redeem Vouchers',
	'Send to Wallet',
	'Redeem Products'
]


for (String tab : tabs) {

	UIActions.comment(
		"===== TAB: " + tab + " =====",
		"Process " + tab + " Tab"
	)


	// =================================================
	// CLICK TAB
	// =================================================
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
		3,
		"Wait For " + tab + " Content"
	)


	// =================================================
	// CLICK LOAD MORE UNTIL DISAPPEARS
	// =================================================
	while (true) {

		TestObject loadMoreObj = new TestObject().addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//div[contains(@class,'v-window-item--active')]//button[.//span[contains(normalize-space(),'Load more')]]"
		)

		List<WebElement> loadMoreBtns =
			UIActions.findWebElements(
				loadMoreObj,
				3
			)

		if (loadMoreBtns.size() == 0) {

			UIActions.comment(
				"NO LOAD MORE BUTTON",
				"Load More Check"
			)

			break
		}

		WebElement loadBtn = loadMoreBtns[0]

		if (loadBtn.isDisplayed() && loadBtn.isEnabled()) {

			UIActions.comment(
				"CLICKING LOAD MORE",
				"Load More Items"
			)

			try {

				loadBtn.click()

				UIActions.delay(
					2,
					"Wait After Load More"
				)

			} catch (Exception e) {

				UIActions.executeJavaScript(
					"arguments[0].click();",
					Arrays.asList(loadBtn),
					"JavaScript Click Load More"
				)

				UIActions.delay(
					2,
					"Wait After Load More"
				)
			}

		} else {

			break
		}
	}


	// =================================================
	// GET ALL REDEEM BUTTONS
	// =================================================
	TestObject redeemButtonsObj = new TestObject().addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//div[contains(@class,'v-window-item--active')]//button[.//span[normalize-space()='Redeem']]"
	)

	List<WebElement> buttons =
		UIActions.findWebElements(
			redeemButtonsObj,
			10
		)

	int activeCount = 0
	int inactiveCount = 0


	// =================================================
	// VERIFY BUTTON STATES
	// =================================================
	for (WebElement btn : buttons) {

		String cls = btn.getAttribute("class")
		String disabled = btn.getAttribute("disabled")

		boolean isDisabled =
			disabled != null ||
			(cls != null && cls.contains("v-btn--disabled"))


		if (!isDisabled && btn.isDisplayed()) {

			activeCount++

			// Selenium-level verification because btn
			// is already a WebElement.
			assert btn.isEnabled() :
				"Redeem button should be enabled"

			UIActions.comment(
				"BUTTON VERIFIED → ACTIVE",
				"Verify Active Redeem Button"
			)

		} else {

			inactiveCount++

			assert isDisabled :
				"Redeem button should be disabled"

			UIActions.comment(
				"BUTTON VERIFIED → INACTIVE",
				"Verify Inactive Redeem Button"
			)
		}
	}


	// =================================================
	// VERIFY ITEMS EXIST
	// =================================================
	UIActions.verifyGreaterThan(
		activeCount + inactiveCount,
		0,
		"Verify Redeem Items Exist"
	)


	// =================================================
	// OUTPUT
	// =================================================
	UIActions.comment(
		"===================================",
		"Tab Summary"
	)

	UIActions.comment(
		"TAB: " + tab,
		"Tab Summary"
	)

	UIActions.comment(
		"USER POINTS        : " + userPoints,
		"Tab Summary"
	)

	UIActions.comment(
		"ACTIVE ITEMS       : " + activeCount,
		"Tab Summary"
	)

	UIActions.comment(
		"INACTIVE ITEMS     : " + inactiveCount,
		"Tab Summary"
	)

	UIActions.comment(
		"TOTAL ITEMS        : " + (activeCount + inactiveCount),
		"Tab Summary"
	)

	UIActions.comment(
		"===================================",
		"Tab Summary"
	)
}

UIActions.closeBrowser(
	"Close Browser"
)
