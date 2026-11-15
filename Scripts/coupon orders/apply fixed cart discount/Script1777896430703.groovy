import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import com.kms.katalon.core.testobject.*
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import com.kms.katalon.core.testobject.ConditionType

import org.openqa.selenium.WebDriver as WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory


import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "coupon orders ",
	
		feature: "fixed cart discount order ",
	
		story: "fixed cart discount order",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)

UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)

// 3. Load cookies from file
File file = new File("cookies.data")
def cookies = file.withObjectInputStream { input ->
    input.readObject()
}

// 4. Add cookies to browser
def driver = DriverFactory.getWebDriver()
cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}

println('Cookies loaded successfully')

// 5. Refresh page to apply session
UIActions.refresh()

// 6. Now you should be logged in
//CustomKeywords.'auth.Login.loginWithOTP'('1800905055', '8709')

UIActions.waitForPageLoad(20)

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    2
)

CustomKeywords.'actions.CouponOrders.placeOrdercoupon'(
    "fixed_cart",
    20,
    "testcouponfixedcart"
)

CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

UIActions.waitForPageLoad(20)

UIActions.closeBrowser()