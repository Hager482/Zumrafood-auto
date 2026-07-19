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
import static com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords.*
import java.net.HttpURLConnection
import java.net.URL
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.Cookie as Cookie
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

// Step 1: Open browser
WebUI.openBrowser('')

// Step 2: Navigate to your website
String baseUrl = 'https://www.zumrahub.com/en'
WebUI.navigateToUrl(baseUrl)

File file = new File('cookies.data')

def cookies = file.withObjectInputStream({ def input ->
		input.readObject()
	})

def driver = DriverFactory.getWebDriver()

cookies.each({ def cookie ->
		driver.manage().addCookie(cookie)
	})

println('Cookies loaded successfully')

// ✅ هات كل الروابط مرة واحدة كـ Strings
List<WebElement> elements = driver.findElements(By.tagName("a"))

List<String> urls = new ArrayList<>()

for (WebElement el : elements) {
    try {
        String href = el.getAttribute("href")
        if (href != null && href.startsWith("http")) {
            urls.add(href)
        }
    } catch (Exception e) {
        println("⚠️ Skipped stale element")
    }
}

println("Total valid URLs: " + urls.size())

// ✅ اشتغل على URLs بدل elements
for (String url : urls) {

    try {
        URL linkUrl = new URL(url)
        HttpURLConnection connection = (HttpURLConnection) linkUrl.openConnection()
        connection.setConnectTimeout(5000)
        connection.connect()

        int responseCode = connection.getResponseCode()

        if (responseCode >= 400) {
            println("❌ Broken Link: " + url + " --> " + responseCode)
        } else {
            println("✅ Valid Link: " + url + " --> " + responseCode)
        }

    } catch (Exception e) {
        println("⚠️ Error checking: " + url)
    }
}

// Step 5: Close browser
WebUI.closeBrowser()

