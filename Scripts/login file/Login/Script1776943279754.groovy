import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "login module  ",
	
		feature: "login ",
	
		story: "login",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)

// ===== Open Browser =====
UIActions.openBrowser("", "Open Browser")

// ===== Navigate =====
UIActions.navigateToUrl(
	"https://www.zumrafood.com/en",
	"Navigate To Zumra"
)

// ===== Open Login =====
UIActions.click(
	findTestObject('Cart count/Page_Zumra - The Republic of Asian Ingredients/span_Login'),
	"Click Login"
)

// ===== Enter Mobile =====
UIActions.setText(
	findTestObject('Cart count/Page_Login  Zumra - The Republic of Asian Ingredients/input__input-1819'),
	'01800905055',
	"Enter Mobile Number"
)

// ===== Continue =====
UIActions.click(
	findTestObject('Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/span_Continue'),
	"Click Continue"
)

// ===== Enter OTP =====
UIActions.setText(
	findTestObject('Cart count/Page_1 new message/input_otp-input'),
	'8',
	"Enter OTP Digit 1"
)

UIActions.setText(
	findTestObject('Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/input_otp-input'),
	'7',
	"Enter OTP Digit 2"
)

UIActions.setText(
	findTestObject('/Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/input_otp-input_1'),
	'0',
	"Enter OTP Digit 3"
)

UIActions.setText(
	findTestObject('Cart count/Page_1 new message/input_otp-input_1'),
	'9',
	"Enter OTP Digit 4"
)

// ===== Submit OTP =====
UIActions.click(
	findTestObject('/Cart count/Page_1 new message/span_Continue'),
	"Submit OTP"
)


UIActions.waitForPageLoad(
	20,
	"Wait After Login"
)


// ===== Close Popup If It Appears =====
CustomKeywords.'auth.Login.closePopupIfAppears'(10)


// ===== Verify Login =====
UIActions.verifyMatch(
	UIActions.getUrl(),
	".*zumrafood\\.com/en.*",
	true,
	"Verify Login Success"
)


UIActions.delay(
	3,
	"Wait For Cookies Creation"
)




// ===== Save Cookies =====
UIActions.saveCookies(
	System.getProperty("user.dir") + "/cookies.data",
	"Save Login Cookies"
)


import com.kms.katalon.core.webui.driver.DriverFactory

println(
	"Cookies count = " +
	DriverFactory.getWebDriver()
	.manage()
	.getCookies()
	.size()
)

println("Cookies saved successfully")


UIActions.closeBrowser(
	"Close Browser"
)