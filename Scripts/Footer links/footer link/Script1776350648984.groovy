import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.TestObject

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "footer links",
	
		feature: "footer link ",
	
		story: "footer link",
	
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

UIActions.delay(5, "Wait For Home Page")

// ===============================
// REUSABLE FUNCTION
// ===============================
def verifyFooterLink(TestObject obj, String expectedUrl, String expectedText) {

    UIActions.scrollToElement(
        obj,
        5,
        "Scroll To Footer Link"
    )

    UIActions.click(
        obj,
        "Click Footer Link"
    )

    UIActions.delay(
        3,
        "Wait For Page"
    )

    String currentUrl = UIActions.getUrl(
        "Get Current URL"
    )

    UIActions.verifyMatch(
        currentUrl,
        ".*" + expectedUrl + ".*",
        true,
        "Verify URL"
    )

    UIActions.verifyNotEqual(
        UIActions.getWindowTitle("Get Window Title"),
        "",
        "Verify Window Title"
    )

    UIActions.verifyTextPresent(
        expectedText,
        false,
        "Verify Text Present"
    )

    UIActions.comment(
        "Passed: " + expectedText,
        "Log Result"
    )

    UIActions.back(
        "Navigate Back"
    )

    UIActions.delay(
        3,
        "Wait After Back"
    )
}

// ===============================
// FOOTER LINKS TESTS
// ===============================

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_About Us'),
    "about-us",
    "About Us"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Contact Us'),
    "contact-us",
    "Contact Us"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Recipes'),
    "recipes",
    "Recipes"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Chefs'),
    "chefs",
    "Chefs"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Customer Service'),
    "customer-service",
    "Customer Service"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_DeliveryReturn'),
    "delivery-return",
    "Delivery"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Privacy Policy'),
    "privacy-policy",
    "Privacy Policy"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Terms and Conditions'),
    "terms-conditions",
    "Terms"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_Cookies Policy'),
    "cookies-policy",
    "Cookies"
)

verifyFooterLink(
    findTestObject('footer links/Page_Zumra - The Republic of Asian Ingredients/span_FAQs'),
    "faqs",
    "FAQs"
)

UIActions.closeBrowser(
    "Close Browser"
)