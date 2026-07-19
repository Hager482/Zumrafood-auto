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

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/div_View all'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/div_View all'))

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All'))

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Shop  Zumra - The Republic of Asian In_2d3c8c/div_Home Categories'))

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_2'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_2'))

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/h3_Zumra Products'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_3'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_3'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/h3_Zumra Products'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_4'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_4'))

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/h3_Zumra Products'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_5'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_5'))

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/h3_Zumra Products'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_6'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_6'))

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/h3_Zumra Products'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.back()

WebUI.scrollToElement(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_7'), 
    0)

WebUI.click(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/span_View All_7'))

WebUI.verifyElementVisible(findTestObject('Featured Sections Objects/View All Links Navigate Correctly Objects/Page_Zumra - The Republic of Asian Ingredients/h3_Zumra Products'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.closeBrowser()

