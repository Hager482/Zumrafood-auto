
import framework.UIActions
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebDriver
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import java.io.File

import framework.ReportMetadata

import org.openqa.selenium.Keys


ReportMetadata.set(
	
		module: "checkout flow",
	
		feature: "subtotal at cart matches price ",
	
		story: "subtotal at cart matches price",
	
		priority: "high",
	
		severity: "high",
	
	
	
	)


UIActions.openBrowser(
    'https://www.zumrafood.com/en/',
    'Open ZumraFood Website'
)
// ======================
// Load Cookies
// ======================

File file = new File("cookies.data")

def cookies = file.withObjectInputStream { input ->
    input.readObject()
}

WebDriver driver = DriverFactory.getWebDriver()

cookies.each { cookie ->
    driver.manage().addCookie(cookie)
}

println("Cookies loaded successfully")

UIActions.refresh()

UIActions.waitForPageLoad(20)

// ======================
// Add Products
// ======================

CustomKeywords.'actions.CartActions.addRandomItemsAndVerifyCart'(
    'Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/button_Add To Cart',
    'Cart count/Page_1 new message/a_4',
    3
)

// ======================
// Open Cart
// ======================

UIActions.click(
    findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img')
)

// ======================
// Verify Subtotal
// ======================

CustomKeywords.'cart.CartUtils.verifySubtotalCorrect'()

UIActions.closeBrowser()