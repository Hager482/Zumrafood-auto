package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import framework.UIActions
import org.openqa.selenium.WebElement

class handlepopupaddress {

	@Keyword
	def handleAddressPopup() {

		TestObject popup = new TestObject()
		popup.addProperty("xpath", ConditionType.EQUALS,
				"//h3[contains(.,'add your address')]")

		if (!UIActions.verifyElementPresent(popup, 5, "Verify Address Popup")) {

			UIActions.comment("No address popup")
			return
		}

		UIActions.comment("Address popup detected")

		setText("title", "Home")
		setText("full_name", "Test User")
		setText("phone_number", "01000000000")
		setText("street", "Nasr City Street")
		setText("building", "10")
		setText("floor", "3")
		setText("flat", "12")

		TestObject map = new TestObject()
		map.addProperty("xpath", ConditionType.EQUALS,
				"//div[contains(@class,'leaflet-container')]")

		UIActions.waitForElementClickable(map, 10, "Wait For Map")
		UIActions.click(map, "Click Map")

		TestObject addBtn = new TestObject()
		addBtn.addProperty("xpath", ConditionType.EQUALS,
				"//button[.//span[contains(.,'Add New Address')]]")

		UIActions.click(addBtn)

	}

	// ================= TEXT =================
	def setText(String name, String value) {

		TestObject input = new TestObject()
		input.addProperty("xpath", ConditionType.EQUALS,
				"//input[@name='" + name + "']")

		UIActions.setText(input, value, "Enter " + name)
	}

	// ================= MAIN =================
	@Keyword
	def placeOrder() {

		UIActions.click(findTestObject('Cart empty/Page_Zumra - The Republic of Asian Ingredients/img_img'))

		UIActions.executeJavaScript("""
			document.querySelectorAll('iframe').forEach(function(f){
				f.style.display='none';
				f.style.pointerEvents='none';
				f.style.visibility='hidden';
			});
		""", null, "Hide Iframes")

		UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))

		handleAddressPopup()


		UIActions.scrollToElement(
				findTestObject('cancel order/Page_1 new message/div_Today Delivery'),
				10,
				"Scroll To Delivery Options"
				)

		boolean isTodaySelected = false

		TestObject today = new TestObject()
		today.addProperty("xpath", ConditionType.EQUALS,
				"//div[@role='option' and .//div[contains(text(),'Today Delivery')]]")

		boolean todayAvailable =
				UIActions.verifyElementPresent(today, 3, "Verify Today Delivery") &&
				UIActions.verifyElementClickable(today, "Verify Today Delivery Clickable")

		if (todayAvailable) {

			UIActions.comment("Today Delivery Selected")

			UIActions.click(today)

			isTodaySelected = true

		} else {

			UIActions.comment("Schedule Delivery Selected")

			TestObject schedule = new TestObject()
			schedule.addProperty("xpath", ConditionType.EQUALS,
					"//div[@role='option' and .//div[contains(text(),'Schedule Delivery')]]")

			UIActions.click(schedule)

			TestObject dateObj = new TestObject()
			dateObj.addProperty("xpath", ConditionType.EQUALS,
					"//div[contains(@class,'v-date-picker-table')]//button[not(@disabled)]")

			List<WebElement> dates = UIActions.findWebElements(dateObj, 10)

			boolean booked = false

			for (WebElement date : dates) {

				String dateText = date.getText()

				if (!(dateText ==~ /\\d+/))
					continue

				UIActions.comment("Trying Date : " + dateText)

				date.click()

				UIActions.delay(2, "Wait After Selecting Date")

				TestObject slotObj = new TestObject()
				slotObj.addProperty("xpath", ConditionType.EQUALS,
						"//div[@role='listbox']//div[@role='option' and not(contains(@class,'disabled'))]")

				List<WebElement> slots = UIActions.findWebElements(slotObj, 5)
				
				for (WebElement slot : slots) {
					
										String label = slot.getText()
					
										if (label.contains("Morning") ||
												label.contains("Afternoon") ||
												label.contains("Evening")) {
					
											slot.click()
					
											booked = true
					
											break
										}
									}
					
									if (booked)
										break
								}
							}
					
							if (isTodaySelected) {
					
								UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))
					
							} else {
					
								TestObject continueBtn = new TestObject()
								continueBtn.addProperty("xpath", ConditionType.EQUALS,
										"//button[.//span[normalize-space()='Continue']]")
					
								UIActions.click(continueBtn)
					
								UIActions.click(findTestObject('cancel order/Page_1 new message/button_Proceed To Checkout'))
							}
					
							UIActions.click(findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Place Order'))
					
							UIActions.click(findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/button_Confirm Order'))
					
							TestObject successMsg =
									findTestObject('cancel order/Page_1 new message/span_Your order has been received')
					
							UIActions.waitForElementPresent(
									successMsg,
									20,
									"Wait For Success Message"
							)
					
							UIActions.verifyMatch(
									UIActions.getText(successMsg, "Get Success Message"),
									"(?s).*Your order has been received.*",
									true,
									"Verify Success Message"
							)
						}
					}