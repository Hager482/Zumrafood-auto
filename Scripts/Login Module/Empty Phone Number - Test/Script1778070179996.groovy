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
import report.ReportLogger

import framework.UIActions
import framework.ReportMetadata


//======================================================
// Test Metadata
//======================================================

//======================================================
// Test Metadata
//======================================================

ReportMetadata.set(

    module: "Authentication",

    feature: "Login",

    story: "Invalid Email and Password Validations",

    priority: "High",

    severity: "Critical",

    requirement: "LOGIN-003"

)

//======================================================
// Test Steps
//======================================================

UIActions.openBrowser(
    "https://www.zumrahub.com/en",
    "Open Zumrahub Website"
)

UIActions.click(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/span_Login"),
    "Click Login Button"
)

UIActions.click(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/span_Log In With Email"),
    "Select Login With Email"
)

UIActions.click(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/span_Log in"),
    "Submit Empty Login Form"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/div_Email is required"),
    "Email is required",
    "Verify Required Email Validation"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/div_Password is required"),
    "Password is required",
    "Verify Required Password Validation"
)

UIActions.setText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    "aaa",
    "Enter Invalid Email (aaa)"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/div_Email must be valid"),
    "Email must be valid",
    "Verify Invalid Email Format"
)

UIActions.sendKeys(
    findTestObjecta("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE),
    "Clear Email Field"
)

UIActions.setText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    "@@@",
    "Enter Invalid Email (@@@)"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/div_Email must be valid"),
    "Email must be valid",
    "Verify Invalid Email Format"
)

UIActions.sendKeys(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE),
    "Clear Email Field"
)

UIActions.setText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    "123",
    "Enter Numeric Email"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/div_Email must be valid"),
    "Email must be valid",
    "Verify Invalid Numeric Email"
)

UIActions.sendKeys(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE),
    "Clear Email Field"
)

UIActions.setText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Email Address"),
    "mohameddevelshahat@gmail.com",
    "Enter Valid Email"
)

UIActions.click(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Password"),
    "Focus Password Field"
)

UIActions.setEncryptedText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Password"),
    "tzH6RvlfSTg=",
    "Enter Short Password"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/div_Password must be greater than 8 characters"),
    "Password must be greater than 8 characters",
    "Verify Password Length Validation"
)

UIActions.click(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Password"),
    "Focus Password Field Again"
)

UIActions.sendKeys(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Password"),
    Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE),
    "Clear Password Field"
)

UIActions.setEncryptedText(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/input_Password"),
    "RigbBhfdqODKcAsiUrg+1Q==",
    "Enter Valid Password"
)

UIActions.click(
    findTestObject("Login Module Objects/Invalid Email and Password Validations Objects/Page_Zumra - The Republic of Asian Ingredients/span_Log in"),
    "Click Login"
)

UIActions.verifyElementText(
    findTestObject("Login Module Objects/Invalid Phone Number Format Objects/Page_Zumra - The Republic of Asian Ingredients/span_Youre logged-in successfully"),
    "You're logged-in successfully",
    "Verify Successful Login"
)

UIActions.closeBrowser(
    "Close Browser"
)