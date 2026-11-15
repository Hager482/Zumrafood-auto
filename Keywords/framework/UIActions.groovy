package framework

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import report.ReportLogger
import org.openqa.selenium.Cookie
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.Keys
import java.io.File
import java.util.Arrays

import org.openqa.selenium.WebElement

import com.kms.katalon.core.webui.common.WebUiCommonHelper


public class UIActions {

	@Keyword
static void click(TestObject obj) {

    click(obj, "Click Element")

}


@Keyword
static void verifyNotMatch(String actual, String expected, boolean regex) {

	verifyNotMatch(actual, expected, regex, "Verify Not Match")

}

@Keyword
static void verifyNotMatch(
	String actual,
	String expected,
	boolean regex,
	String stepName
) {

	try {

		ReportLogger.info(stepName)

		WebUI.verifyNotMatch(actual, expected, regex)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void click(TestObject obj, String stepName) {

    try {

        ReportLogger.info(stepName)

        WebUI.scrollToElement(obj, 10)
        WebUI.waitForElementClickable(obj, 10)

        // Hide iframe if present
        WebUI.executeJavaScript(
            "var iframe = document.querySelector('iframe'); if (iframe) iframe.style.display='none';",
            null
        )

        WebUI.delay(1)

        WebUI.click(obj)

        ReportLogger.pass(stepName)

    } catch (Exception ex) {

        ReportLogger.warning("Normal Click Failed... Trying JavaScript Click")

        try {

            WebElement element = WebUiCommonHelper.findWebElement(obj, 10)

            WebUI.executeJavaScript(
                "arguments[0].click();",
                Arrays.asList(element)
            )

            ReportLogger.pass(stepName + " (JavaScript Click)")

        } catch (Exception e) {

            ReportLogger.fail(stepName)

            throw e
        }
    }
}


@Keyword
static void back() {

	back("Navigate Back")

}

@Keyword
static void back(String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.back()

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void verifyGreaterThan(Object actual, Object expected) {

	verifyGreaterThan(
		actual,
		expected,
		"Verify Greater Than"
	)

}

@Keyword
static void verifyGreaterThan(
	Object actual,
	Object expected,
	String stepName
) {

	try {

		ReportLogger.info(stepName)

		WebUI.verifyGreaterThan(
			actual,
			expected
		)

		ReportLogger.pass(
			stepName + " - Passed"
		)

	} catch (Exception e) {

		ReportLogger.fail(
			stepName + " - Failed"
		)

		throw e
	}
}

@Keyword
static String getWindowTitle() {

	return getWindowTitle("Get Window Title")

}

@Keyword
static String getWindowTitle(String stepName) {

	try {

		ReportLogger.info(stepName)

		String title = WebUI.getWindowTitle()

		ReportLogger.pass(stepName + " - Passed")

		return title

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void verifyTextPresent(String text, boolean isRegex) {

	verifyTextPresent(text, isRegex, "Verify Text Present")

}

@Keyword
static void verifyTextPresent(
	String text,
	boolean isRegex,
	String stepName
) {

	try {

		ReportLogger.info(stepName)

		WebUI.verifyTextPresent(text, isRegex)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void verifyNotEqual(Object actual, Object expected) {

	verifyNotEqual(actual, expected, "Verify Not Equal")

}

@Keyword
static void verifyNotEqual(
	Object actual,
	Object expected,
	String stepName
) {

	try {

		ReportLogger.info(stepName)

		WebUI.verifyNotEqual(actual, expected)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void log(String message) {

	log(message, "Log Message")

}

@Keyword
static void log(
	String message,
	String stepName
) {

	try {

		ReportLogger.info(stepName)

		println(message)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void verifyWindowTitleNotEmpty() {

	verifyWindowTitleNotEmpty("Verify Window Title")

}

@Keyword
static void verifyWindowTitleNotEmpty(String stepName) {

	try {

		ReportLogger.info(stepName)

		String title = WebUI.getWindowTitle()

		WebUI.verifyNotEqual(title, "")

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void switchToWindowIndex(int index) {

	switchToWindowIndex(index, "Switch To Window")

}

@Keyword
static void switchToWindowIndex(int index, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.switchToWindowIndex(index)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void closeWindowIndex(int index) {

	closeWindowIndex(index, "Close Window")

}

@Keyword
static void closeWindowIndex(int index, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.closeWindowIndex(index)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}
@Keyword
static void switchToFrame(TestObject frame, int timeout) {

	switchToFrame(frame, timeout, "Switch To Frame")

}

@Keyword
static void switchToFrame(TestObject frame, int timeout, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.switchToFrame(frame, timeout)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void maximizeWindow() {

	maximizeWindow("Maximize Window")

}

@Keyword
static void maximizeWindow(String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.maximizeWindow()

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void jsClick(TestObject obj){

	jsClick(obj,"JavaScript Click")

}

@Keyword
static void jsClick(TestObject obj,String stepName){

	try{

		ReportLogger.info(stepName)

		WebElement element = WebUiCommonHelper.findWebElement(obj,10)

		WebUI.executeJavaScript(

			"arguments[0].click();",

			Arrays.asList(element)

		)

		ReportLogger.pass(stepName + " - Passed")

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}
	
	@Keyword
static void openBrowser(String url) {

    openBrowser(url, "Open Browser")

}

@Keyword
static void openBrowser(String url, String stepName) {

    try {

        ReportLogger.info(stepName)

        WebUI.openBrowser(url)

        WebUI.maximizeWindow()

        ReportLogger.pass(stepName + " - Passed")

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e

    }

}

@Keyword
static void refresh() {

	refresh("Refresh Page")

}

@Keyword
static void refresh(String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.refresh()

		ReportLogger.pass(stepName + " - Passed")

	} catch(Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}
}
@Keyword
static void waitForPageLoad(int timeout) {

	waitForPageLoad(timeout, "Wait For Page Load")

}

@Keyword
static void waitForPageLoad(int timeout, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.waitForPageLoad(timeout)

		ReportLogger.pass(stepName + " - Passed")

	} catch(Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}
@Keyword
static void scrollToElement(TestObject obj,int timeout) {

	scrollToElement(obj,timeout,"Scroll To Element")

}

@Keyword
static void scrollToElement(TestObject obj,int timeout,String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.scrollToElement(obj, timeout)

		ReportLogger.pass(stepName + " - Passed")

	} catch(Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}
@Keyword
static void waitForElementVisible(TestObject obj,int timeout){

	waitForElementVisible(obj,timeout,"Wait Element Visible")

}

@Keyword
static void waitForElementVisible(TestObject obj,int timeout,String stepName){

	try{

		ReportLogger.info(stepName)

		WebUI.waitForElementVisible(obj, timeout)

		ReportLogger.pass(stepName + " - Passed")

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}

@Keyword
static void verifyElementVisible(TestObject obj){

	verifyElementVisible(obj,"Verify Element Visible")

}

@Keyword
static void verifyElementVisible(TestObject obj,String stepName){

	try{

		ReportLogger.info(stepName)

		WebUI.verifyElementVisible(obj)

		ReportLogger.pass(stepName + " - Passed")

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}
	@Keyword
static void setText(TestObject obj, String value) {

    setText(obj, value, "Enter Text")

}

@Keyword
static void setEncryptedText(TestObject obj, String encryptedText) {

	setEncryptedText(obj, encryptedText, "Enter Encrypted Text")

}

@Keyword
static void setEncryptedText(TestObject obj, String encryptedText, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.setEncryptedText(obj, encryptedText)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		ReportLogger.fail(e.getMessage())

		throw e

	}

}

@Keyword
static void setText(TestObject obj, String value, String stepName) {

    try {

        ReportLogger.info(stepName)

        WebUI.setText(obj, value)

        ReportLogger.pass(stepName + " - Passed")

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e
    }

}
	@Keyword
static void verifyElementText(TestObject obj, String expected) {

    verifyElementText(obj, expected, "Verify Element Text")

}

@Keyword
static void verifyElementText(TestObject obj, String expected, String stepName) {

    try {

        ReportLogger.info(stepName)

        WebUI.verifyElementText(obj, expected)

        ReportLogger.pass(stepName + " - Passed")

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e
    }

}
	@Keyword
static void acceptAlert() {

    acceptAlert("Accept Alert")

}

@Keyword
static void acceptAlert(String stepName) {

    try {

        ReportLogger.info(stepName)

        WebUI.acceptAlert()

        ReportLogger.pass(stepName + " - Passed")

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e

    }

}
	@Keyword
static void closeBrowser() {

    closeBrowser("Close Browser")

}

@Keyword
static void closeBrowser(String stepName) {

    try {

        ReportLogger.info(stepName)

        WebUI.closeBrowser()

        ReportLogger.pass(stepName + " - Passed")

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e

    }

}
	@Keyword
static void saveCookies(String fileName) {

    saveCookies(fileName, "Save Cookies")

}

@Keyword
static void sendKeys(TestObject obj, String keys) {

	sendKeys(obj, keys, "Send Keys")

}

@Keyword
static void sendKeys(TestObject obj, String keys, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.sendKeys(obj, keys)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		ReportLogger.fail(e.getMessage())

		throw e
	}

}

@Keyword
static void saveCookies(String fileName, String stepName) {

    try {

        ReportLogger.info(stepName)

        def cookies = DriverFactory.getWebDriver().manage().getCookies()

        File file = new File(fileName)

        file.withObjectOutputStream { out ->
            out.writeObject(cookies)
        }

        ReportLogger.pass(stepName + " - Passed")

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e
    }

}

@Keyword
static int getNumberFromText(TestObject obj){

	try {

		ReportLogger.info("Get Number From Text")

		String text = WebUI.getText(obj)
		String cleaned = text.replaceAll("[^0-9]", "")

		int value = cleaned ? cleaned.toInteger() : 0

		ReportLogger.pass("Get Number From Text - Passed")

		return value

	} catch(Exception e){

		ReportLogger.fail("Get Number From Text - Failed")

		throw e
	}
}

@Keyword
static void waitForElementNotPresent(TestObject obj, int timeout){

	waitForElementNotPresent(
		obj,
		timeout,
		"Wait For Element Not Present"
	)

}


@Keyword
static void waitForElementNotPresent(
	TestObject obj,
	int timeout,
	String stepName
){

	try{

		ReportLogger.info(stepName)

		WebUI.waitForElementNotPresent(
			obj,
			timeout
		)

		ReportLogger.pass(stepName + " - Passed")

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}

@Keyword
static void comment(String message) {

	comment(message, "Comment")

}

@Keyword
static void comment(String message, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.comment(message)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static boolean verifyElementClickable(TestObject obj) {

	return verifyElementClickable(obj, "Verify Element Clickable")

}

@Keyword
static boolean verifyElementClickable(TestObject obj, String stepName) {

	try {

		ReportLogger.info(stepName)

		boolean result = WebUI.verifyElementClickable(
			obj,
			FailureHandling.OPTIONAL
		)

		if (result) {

			ReportLogger.pass(stepName + " - Passed")

		} else {

			ReportLogger.warning(stepName + " - Not Clickable")

		}

		return result

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void verifyEqual(Object actual, Object expected) {

	verifyEqual(actual, expected, "Verify Equal")

}


@Keyword
static void verifyEqual(Object actual, Object expected, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.verifyEqual(actual, expected)

		ReportLogger.pass(stepName + " - Passed")

	} catch(Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}

@Keyword
static Object executeJavaScript(String script, Object arguments) {

	executeJavaScript(script, arguments, "Execute JavaScript")

}


@Keyword
static Object executeJavaScript(String script, Object arguments, String stepName) {

	try {

		ReportLogger.info(stepName)

		Object result = WebUI.executeJavaScript(script, arguments)

		ReportLogger.pass(stepName + " - Passed")

		return result

	} catch(Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}

@Keyword
static String getUrl(){

	return getUrl("Get Current URL")

}


@Keyword
static String getUrl(String stepName){

	try {

		ReportLogger.info(stepName)

		String url = WebUI.getUrl()

		ReportLogger.pass(stepName + " - Passed")

		return url

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}

@Keyword
static void verifyElementAttributeValue(
	TestObject obj,
	String attribute,
	String expected,
	int timeout
){

	verifyElementAttributeValue(
		obj,
		attribute,
		expected,
		timeout,
		"Verify Attribute Value"
	)

}


@Keyword
static void verifyElementAttributeValue(
	TestObject obj,
	String attribute,
	String expected,
	int timeout,
	String stepName
){

	try {

		ReportLogger.info(stepName)

		WebUI.verifyElementAttributeValue(
			obj,
			attribute,
			expected,
			timeout
		)

		ReportLogger.pass(stepName + " - Passed")

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}




@Keyword
static Object executeJavaScript(String script, List arguments, String stepName) {

	try {

		ReportLogger.info(stepName)

		Object result = WebUI.executeJavaScript(script, arguments)

		ReportLogger.pass(stepName + " - Passed")

		return result

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}


@Keyword
static void navigateToUrl(String url) {

	navigateToUrl(url, "Navigate To URL")

}


@Keyword
static void navigateToUrl(String url, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.navigateToUrl(url)

		ReportLogger.pass(stepName + " - Passed")

	} catch(Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}

@Keyword
static String getAttribute(TestObject obj, String attribute) {

    return getAttribute(obj, attribute, "Get Attribute")

}

@Keyword
static String getAttribute(TestObject obj,
                           String attribute,
                           String stepName) {

    try {

        ReportLogger.info(stepName)

        String value = WebUI.getAttribute(obj, attribute)

        ReportLogger.pass(stepName + " - Passed")

        return value

    } catch (Exception e) {

        ReportLogger.fail(stepName + " - Failed")

        throw e

    }

}




@Keyword
static WebElement findWebElement(TestObject obj, int timeout) {

	return WebUiCommonHelper.findWebElement(obj, timeout)

}

@Keyword
static List<WebElement> findWebElements(TestObject obj, int timeout) {

	return WebUiCommonHelper.findWebElements(obj, timeout)

}

@Keyword
static String getText(TestObject obj) {

	return getText(obj, "Get Text")

}

@Keyword
static String getText(TestObject obj, String stepName) {

	try {

		ReportLogger.info(stepName)

		String text = WebUI.getText(obj)

		ReportLogger.pass(stepName + " - Passed")

		return text

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void verifyMatch(String actual, String expected, boolean regex) {

	verifyMatch(actual, expected, regex, "Verify Match")

}

@Keyword
static void verifyMatch(String actual, String expected, boolean regex, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.verifyMatch(actual, expected, regex)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static boolean verifyElementPresent(TestObject obj, int timeout) {

	return verifyElementPresent(obj, timeout, "Verify Element Present")

}

@Keyword
static boolean verifyElementPresent(TestObject obj, int timeout, String stepName) {

	try {

		ReportLogger.info(stepName)

		boolean present = WebUI.verifyElementPresent(
			obj,
			timeout,
			FailureHandling.OPTIONAL
		)

		if (present) {

			ReportLogger.pass(stepName + " - Element Found")

		} else {

			ReportLogger.warning(stepName + " - Element Not Found")

		}

		return present

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}


@Keyword
static void waitForElementPresent(TestObject obj, int timeout) {

	waitForElementPresent(obj, timeout, "Wait For Element Present")

}

@Keyword
static void waitForElementPresent(TestObject obj, int timeout, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.waitForElementPresent(obj, timeout)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}

@Keyword
static void waitForElementClickable(TestObject obj, int timeout) {

	waitForElementClickable(obj, timeout, "Wait For Element Clickable")

}

@Keyword
static void waitForElementClickable(TestObject obj, int timeout, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.waitForElementClickable(obj, timeout)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}


@Keyword
static void delay(int seconds) {

	delay(seconds, "Delay " + seconds + " Seconds")

}

@Keyword
static void delay(int seconds, String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.delay(seconds)

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}


@Keyword
static boolean verifyElementNotPresent(TestObject obj, int timeout) {

	return verifyElementNotPresent(
		obj,
		timeout,
		"Verify Element Not Present"
	)

}


@Keyword
static boolean verifyElementNotPresent(
	TestObject obj,
	int timeout,
	String stepName
){

	try {

		ReportLogger.info(stepName)

		boolean result =
			!WebUI.verifyElementPresent(
				obj,
				timeout,
				FailureHandling.OPTIONAL
			)

		if(result) {

			ReportLogger.pass(stepName + " - Passed")

		}else {

			ReportLogger.warning(stepName + " - Element Still Exists")

		}

		return result

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e
	}

}


@Keyword
static void hideIframes(){

	hideIframes("Hide Iframes")

}


@Keyword
static void hideIframes(String stepName){

	try{

		ReportLogger.info(stepName)

		WebUI.executeJavaScript("""
		
			document.querySelectorAll('iframe').forEach(function(frame){

				frame.style.display='none';
				frame.style.pointerEvents='none';
				frame.style.visibility='hidden';

			});

		""", null)


		ReportLogger.pass(stepName+" - Passed")


	}catch(Exception e){

		ReportLogger.fail(stepName+" - Failed")

		throw e
	}

}


@Keyword
static void clearText(TestObject obj){

	clearText(obj,"Clear Text")

}


@Keyword
static void clearText(TestObject obj,String stepName){

	try{

		ReportLogger.info(stepName)

		WebUI.clearText(obj)

		ReportLogger.pass(stepName+" - Passed")


	}catch(Exception e){

		ReportLogger.fail(stepName+" - Failed")

		throw e
	}

}

@Keyword
static void verifyTextContains(
	TestObject obj,
	String expected
){

	verifyTextContains(
		obj,
		expected,
		"Verify Text Contains"
	)

}


@Keyword
static void verifyTextContains(
	TestObject obj,
	String expected,
	String stepName
){

	try{

		ReportLogger.info(stepName)

		String actual = WebUI.getText(obj)

		assert actual.contains(expected)

		ReportLogger.pass(stepName+" - Passed")


	}catch(Exception e){

		ReportLogger.fail(stepName+" - Failed")

		throw e
	}

}

@Keyword
static void takeScreenshot() {

	takeScreenshot("Take Screenshot")

}

@Keyword
static void takeScreenshot(String stepName) {

	try {

		ReportLogger.info(stepName)

		WebUI.takeScreenshot()

		ReportLogger.pass(stepName + " - Passed")

	} catch (Exception e) {

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}



@Keyword
static void loadCookies(String fileName){

	loadCookies(fileName,"Load Cookies")

}

@Keyword
static void loadCookies(String fileName,String stepName){

	try{

		ReportLogger.info(stepName)

		File file = new File(fileName)

		def cookies = file.withObjectInputStream{

			input ->

			input.readObject()

		}

		def driver = DriverFactory.getWebDriver()

		cookies.each{

			cookie ->

			driver.manage().addCookie(cookie)

		}

		ReportLogger.pass(stepName + " - Passed")

	}catch(Exception e){

		ReportLogger.fail(stepName + " - Failed")

		throw e

	}

}
	
}
