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
	
		feature: " % discount  ",
	
		story: "% discount",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)

// 1. Open browser
UIActions.openBrowser(
    'https://www.zumrafood.com/en',
    'Open ZumraFood Website'
)

// 2. Load cookies from file
File file = new File("cookies.data")
def cookies = file.withObjectInputStream { input ->
    input.readObject()
}

// 3. Add cookies to browser
def driver = DriverFactory.getWebDriver()
cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}

println('Cookies loaded successfully')

// 4. Refresh page to apply session
UIActions.refresh("Refresh Page")

// 5. Wait for page to load
UIActions.waitForPageLoad(20, "Wait For Home Page")

// 6. Now you should be logged in
//CustomKeywords.'auth.Login.loginWithOTP'('1800905055', '8709')

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    2
)

CustomKeywords.'actions.CouponOrders.placeOrdercoupon'(
    "percentage",
    0.10,
    "testcoupon%"
)

CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

UIActions.closeBrowser("Close Browser")