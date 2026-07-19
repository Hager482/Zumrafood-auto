import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.Cookie as Cookie
import org.openqa.selenium.WebDriver as WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.WebElement

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.zumrahub.com/en')

File file = new File('cookies.data')

def cookies = file.withObjectInputStream({ def input ->
		input.readObject()
	})

def driver = DriverFactory.getWebDriver()

cookies.each({ def cookie ->
		driver.manage().addCookie(cookie)
	})

WebUI.refresh()

WebUI.waitForPageLoad(10)
WebUI.click(findTestObject('Category Page - Objects/Category Page Loads with Products - Objects/Page_Zumra - The Republic of Asian Ingredients/a_Shop'))

WebUI.click(findTestObject('Category Page - Objects/Category Page Loads with Products - Objects/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Caf Needs'))

WebUI.click(findTestObject('Category Page - Objects/Category Page Loads with Products - Objects/Page_Caf Needs/strong_Caf Needs'))

// Retrieve All Products
// =====================================

List<WebElement> products = WebUI.findWebElements(
	findTestObject('Object Repository/Category Page - Objects/Category Page Loads with Products - Objects/Number of Products - Object'),15)

// Get Product Count
// =====================================

int actualProductCount = products.size()

println("Actual Product Count = " + actualProductCount)

// Expected Product Count
// =====================================

int expectedProductCount = 15

// Validation
// =====================================

WebUI.verifyEqual(actualProductCount, expectedProductCount)


// =====================================
// Print Product Names
// =====================================

for (WebElement product : products) {

	println(product.getAttribute("title"))
}


WebUI.closeBrowser()

