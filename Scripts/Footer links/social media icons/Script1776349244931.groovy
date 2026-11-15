import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "footer links",
	
		feature: "social media icons ",
	
		story: "social media icons",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)
// ===============================
// OPEN BROWSER
// ===============================
UIActions.openBrowser(
    "https://www.zumrafood.com/en",
    "Open ZumraFood Website"
)

//////////////////////////////////////////////////////
// ================= FACEBOOK =======================
//////////////////////////////////////////////////////

UIActions.scrollToElement(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/fb'),
    5,
    "Scroll To Facebook Icon"
)

UIActions.click(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/fb'),
    "Click Facebook Icon"
)

UIActions.delay(
    3,
    "Wait For Facebook Page"
)

UIActions.switchToWindowIndex(
    1,
    "Switch To Facebook Tab"
)

String fbUrl = UIActions.getUrl(
    "Get Facebook URL"
)

UIActions.verifyMatch(
    fbUrl,
    ".*facebook\\.com/zumrafood.*",
    true,
    "Verify Facebook URL"
)

UIActions.closeWindowIndex(
    1,
    "Close Facebook Tab"
)

UIActions.switchToWindowIndex(
    0,
    "Switch Back To Main Tab"
)

//////////////////////////////////////////////////////
// ================= INSTAGRAM ======================
//////////////////////////////////////////////////////

UIActions.click(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/ig'),
    "Click Instagram Icon"
)

UIActions.delay(
    10,
    "Wait For Instagram Page"
)

UIActions.switchToWindowIndex(
    1,
    "Switch To Instagram Tab"
)

UIActions.waitForPageLoad(
    30,
    "Wait For Instagram Page Load"
)

String igUrl = UIActions.getUrl(
    "Get Instagram URL"
)

UIActions.verifyMatch(
    igUrl,
    ".*instagram\\.com/(zumrafood|accounts/login).*",
    true,
    "Verify Instagram URL"
)

UIActions.closeWindowIndex(
    1,
    "Close Instagram Tab"
)

UIActions.switchToWindowIndex(
    0,
    "Switch Back To Main Tab"
)

//////////////////////////////////////////////////////
// ================= TIKTOK =========================
//////////////////////////////////////////////////////

UIActions.click(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/tiktok'),
    "Click TikTok Icon"
)

UIActions.delay(
    3,
    "Wait For TikTok Page"
)

UIActions.switchToWindowIndex(
    1,
    "Switch To TikTok Tab"
)

String ttUrl = UIActions.getUrl(
    "Get TikTok URL"
)

UIActions.verifyMatch(
    ttUrl,
    ".*tiktok\\.com.*",
    true,
    "Verify TikTok URL"
)

UIActions.closeWindowIndex(
    1,
    "Close TikTok Tab"
)

UIActions.switchToWindowIndex(
    0,
    "Switch Back To Main Tab"
)

//////////////////////////////////////////////////////

UIActions.closeBrowser(
    "Close Browser"
)