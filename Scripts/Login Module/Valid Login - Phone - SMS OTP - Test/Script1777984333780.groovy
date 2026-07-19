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
import report.ReportLogger as ReportLogger
import framework.UIActions
import framework.ReportMetadata

import config.ConfigManager

ReportMetadata.set(
	
		module: "Authentication",
	
		feature: "Login",
	
		story: "Phone Login using OTP",
	
		priority: "High",
	
		severity: "Critical",
	
		requirement: "ZH-101"
	
	)

UIActions.openBrowser("https://www.zumrahub.com/en")

UIActions.click(findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/span_Login'))

UIActions.setText(
    findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/input_Phone Number'),
    '01800909012'
)

UIActions.click(findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/span_Log in'))

UIActions.setText(
    findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/input_otp-input'),
    '8'
)

UIActions.setText(
    findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/input_otp-input_1'),
    '7'
)

UIActions.setText(
    findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/input_otp-input_2'),
    '0'
)

UIActions.setText(
    findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/input_otp-input_3'),
    '9'
)

UIActions.verifyElementText(
    findTestObject('Login Module Objects/Valid Login - Phone SMS OTP Objects/Page_Zumra - The Republic of Asian Ingredients/span_Youre logged-in successfully'),
    "You're logged-in successfully"
)

def cookies = DriverFactory.getWebDriver().manage().getCookies()

File file = new File('cookies.data')

file.withObjectOutputStream({ def out ->
		out.writeObject(cookies)
	})

println('Cookies saved successfully')

UIActions.closeBrowser()
