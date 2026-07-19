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

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/div_v-responsive_sizer'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/a_'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/button_136'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/button_My Cart'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/div_All products'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/button_All products'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/a_Home'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/a_Shop'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/a_My Orders'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/a_Branches'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/a_Contact Us'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/button_en'))

WebUI.verifyElementVisible(findTestObject('Page Load and Layout Objects/Header Components Present Objects/Page_Zumra - The Republic of Asian Ingredients/Search Object'))

WebUI.closeBrowser()

