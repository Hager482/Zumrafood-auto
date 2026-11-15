package auth

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import framework.UIActions

class Login {

    @Keyword
    def loginWithOTP(String phone, String otp = '') {

        UIActions.comment("Starting Login Flow")

        // ===== Login Button =====
        TestObject loginBtn = findTestObject(
            'Object Repository/Cart count/Page_Zumra - The Republic of Asian Ingredients/span_Login'
        )

        UIActions.waitForElementClickable(loginBtn, 20, "Wait For Login Button")
        UIActions.click(loginBtn, "Click Login Button")

        // ===== Phone =====
        TestObject phoneField = findTestObject(
            'Object Repository/Cart count/Page_Login  Zumra - The Republic of Asian Ingredients/input__input-1819'
        )

        UIActions.waitForElementVisible(phoneField, 20, "Wait For Phone Field")
        UIActions.setText(phoneField, phone, "Enter Phone Number")

        // ===== Continue =====
        TestObject continueBtn = findTestObject(
            'Object Repository/Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/span_Continue'
        )

        UIActions.waitForElementClickable(continueBtn, 20, "Wait For Continue Button")
        UIActions.click(continueBtn, "Click Continue")

        // ===== OTP Fields =====
        TestObject otp1 = findTestObject(
            'Object Repository/Cart count/Page_1 new message/input_otp-input'
        )
        TestObject otp2 = findTestObject(
            'Object Repository/Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/input_otp-input'
        )
        TestObject otp3 = findTestObject(
            'Object Repository/Cart count/Page_Login  Zumra - The Republic of Asian I_bb4b1d/input_otp-input_1'
        )
        TestObject otp4 = findTestObject(
            'Object Repository/Cart count/Page_1 new message/input_otp-input_1'
        )

        UIActions.waitForElementVisible(otp1, 20, "Wait For OTP Fields")

        if (phone.startsWith("018")) {

            UIActions.comment("Using Fixed OTP")

            otp = "8709"
            char[] d = otp.toCharArray()

            UIActions.setText(otp1, d[0].toString(), "Enter OTP Digit 1")
            UIActions.setText(otp2, d[1].toString(), "Enter OTP Digit 2")
            UIActions.setText(otp3, d[2].toString(), "Enter OTP Digit 3")
            UIActions.setText(otp4, d[3].toString(), "Enter OTP Digit 4")

        } else {

            UIActions.comment("Waiting For Manual OTP")
            UIActions.delay(25)
        }

        // ===== Submit =====
        TestObject submitBtn = findTestObject(
            'Object Repository/Cart count/Page_1 new message/span_Continue'
        )

        UIActions.waitForElementClickable(submitBtn, 20, "Wait For Submit Button")
        UIActions.click(submitBtn, "Submit OTP")

        UIActions.waitForPageLoad(20, "Wait For Home Page")

        // ===== Close popup if it appears =====
        closePopupIfAppears(5)

        UIActions.comment("Login Completed")
    }

    @Keyword
    def closePopupIfAppears(int timeout = 5) {

        UIActions.comment("Checking if popup appears")

        TestObject exitBtn = new TestObject('popupExitBtn')
        exitBtn.addProperty(
            'xpath',
            ConditionType.EQUALS,
            "//button[contains(@class,'popup-close')]"
        )

        // OPTIONAL = test does NOT fail if the popup isn't there
        boolean popupShown = WebUI.waitForElementVisible(exitBtn, timeout, FailureHandling.OPTIONAL)

        if (popupShown) {
            UIActions.comment("Popup appeared, clicking Exit")
            WebUI.click(exitBtn, FailureHandling.OPTIONAL)
            WebUI.waitForElementNotVisible(exitBtn, 5, FailureHandling.OPTIONAL)
        } else {
            UIActions.comment("No popup, continuing")
        }
    }
}