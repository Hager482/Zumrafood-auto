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
	
		feature: "fixed product discount  ",
	
		story: "fixed product discount",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)

// 1. Open browser and navigate to ZumraFood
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

// 6. Add products
CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    2
)

// 7. Place order with coupon
CustomKeywords.'actions.CouponOrders.placeOrdercoupon'(
    "fixed_product",
    10,
    "testfixedproduct"
)

// 8. Cancel processing order
CustomKeywords.'actions.OrderCancellation.cancelProcessingOrder'()

// 9. Wait before closing
UIActions.waitForPageLoad(20, "Wait Before Closing Browser")

// 10. Close browser
UIActions.closeBrowser("Close Browser")