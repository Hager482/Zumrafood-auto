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
import com.kms.katalon.core.model.FailureHandling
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

WebUI.click(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Zumra - The Republic of Asian Ingredients/span_Shop'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/h2_Our Categories'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Caf Needs'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Specialized chopsticks'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Asian Heaven'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Sauces  Seasonings'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Professional Tools'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Grocery'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Oil  Vinegar'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Essential Spices'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Condiments'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Snacks  Beverages'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Sushi Supplies'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Fruits  Vegetables'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Seafood'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Kitchenware  Disposables'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Sauces Collection'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Flour  Breadcrumbs'))

WebUI.verifyElementVisible(findTestObject('Shop - All Categories Page - Objects/Shop Page Loads All Categories/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/p_Milk  Dairies'))

List<WebElement> categories = WebUI.findWebElements(
	findTestObject('Object Repository/Shop - All Categories Page - Objects/Shop Page Loads All Categories/All Categories Section Object'),15)


// Print Count
println("Total Categories Found = " + categories.size())


// Verification
WebUI.verifyGreaterThan(categories.size(), 0)


// Print Category Names
for (WebElement category : categories) {

	println(category.getText())
}

WebUI.closeBrowser()

