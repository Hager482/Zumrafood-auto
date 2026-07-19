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

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Quick stats'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Quick stats'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Top Category Shop by Categories'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Top Category Shop by Categories'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Zumra Products View All Zumra Half Cut Sushi'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Zumra Products View All Zumra Half Cut Sushi'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_New Arrivals View All Uchibori Rice Vinegar'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_New Arrivals View All Uchibori Rice Vinegar'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_International Cuisine View All Green Soybean'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_International Cuisine View All Green Soybean'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Top Selling View All Green Soybeans Edamame'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Top Selling View All Green Soybeans Edamame'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Hot Deals View All FF Korean Noodles Style U'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Hot Deals View All FF Korean Noodles Style U'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Asian Kitchen View All Uchibori Rice Vinegar'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Asian Kitchen View All Uchibori Rice Vinegar'))

WebUI.scrollToElement(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Sauces  Spices View All Kanetora Hondashi S'), 
    0)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/All Home Page Sections Loads Objects/Page_Zumra - The Republic of Asian Ingredients/div_Sauces  Spices View All Kanetora Hondashi S'))

WebUI.closeBrowser()

