import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import java.util.Arrays
import java.util.Random

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "cart actions",
	
		feature: "add to cart from recommended",
	
		story: "add to cart from recommended",
	
		priority: "med",
	
		severity: "med",
	
	
	
	)

UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// ===== Load Cookies =====
UIActions.loadCookies(
	"cookies.data",
	"Load Login Cookies"
)

WebDriver driver = DriverFactory.getWebDriver()

// ===== Refresh =====
UIActions.refresh("Refresh After Cookies")
UIActions.waitForPageLoad(20, "Wait For Home Page")

// ===== Open Cart =====
UIActions.click(
	findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'),
	"Open Cart"
)

// ===== Cart Count Before =====
String beforeText = UIActions.getText(
	findTestObject('Cart count/Page_1 new message/a_4'),
	"Get Cart Count Before"
)

int before =
	(beforeText.findAll("\\d+") ?
	beforeText.findAll("\\d+")[0] : "0").toInteger()
	
println("Cart BEFORE = ${before}")
UIActions.comment(
    "Cart BEFORE = ${before}",
    "Log Cart Count Before"
)

// ===== Scroll To Recommended Section =====
WebElement recommendedTitle =
	driver.findElement(
		By.xpath("//h4[normalize-space()='Recommended products']")
	)

UIActions.executeJavaScript(
	"arguments[0].scrollIntoView({block:'center'});",
	Arrays.asList(recommendedTitle),
	"Scroll To Recommended Section"
)

UIActions.delay(3, "Wait After Scroll")

// ===== Add Random Products =====
Random random = new Random()

String addBtnXpath =
"//h4[normalize-space()='Recommended products']/following::button[contains(.,'Add To Cart')]"

int itemsToAdd = 2

for(int i = 0; i < itemsToAdd; i++) {

	List<WebElement> buttons =
		driver.findElements(By.xpath(addBtnXpath))

	assert buttons.size() > 0 :
		"No Add To Cart buttons found"

	WebElement button =
		buttons.get(random.nextInt(buttons.size()))

	UIActions.executeJavaScript(
		"arguments[0].scrollIntoView({block:'center'});",
		Arrays.asList(button),
		"Scroll To Product ${i + 1}"
	)

	UIActions.delay(1, "Wait Before Click")

	UIActions.executeJavaScript(
		"arguments[0].click();",
		Arrays.asList(button),
		"Add Product ${i + 1}"
	)

	UIActions.delay(2, "Wait After Add")
}

// ===== Cart Count After =====
String afterText = UIActions.getText(
	findTestObject('Cart count/Page_1 new message/a_4'),
	"Get Cart Count After"
)

int after =
	(afterText.findAll("\\d+") ?
	afterText.findAll("\\d+")[0] : "0").toInteger()

println("Cart AFTER = ${after}")
UIActions.comment(
    "Cart AFTER = ${after}",
    "Log Cart Count After"
)

// ===== Verification =====
UIActions.verifyEqual(
	after,
	before + itemsToAdd,
	"Verify Cart Count Increased"
)

UIActions.closeBrowser(
	"Close Browser"
)