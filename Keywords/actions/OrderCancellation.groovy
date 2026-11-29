package actions

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType

import framework.UIActions

import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import java.util.Arrays


class OrderCancellation {


	@Keyword
	def cancelProcessingOrder() {


		UIActions.comment(
			"🟡 Starting Cancel Order Flow",
			"Start Cancel Order Flow"
		)



		// ===== 1. OPEN WELCOME =====

		UIActions.click(
			findTestObject('add to fav/Page_1 new message/span_Welcome'),
			"Open Profile Menu"
		)



		// ===== 2. MY ORDERS =====

		UIActions.click(
			findTestObject('cancel order/Page_Zumra - The Republic of Asian Ingredients/div_My Orders'),
			"Open My Orders"
		)



		UIActions.delay(
			2,
			"Wait Orders Page"
		)



		// ===== 3. FIND FIRST PROCESSING ORDER CARD =====

		TestObject processingOrder = new TestObject()

		processingOrder.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//div[contains(@class,'zf-order-list-card')][.//span[contains(.,'Processing')]]"
		)



		List<WebElement> orders =
			UIActions.findWebElements(
				processingOrder,
				10
			)



		if(orders.size() == 0){

			assert false : "❌ No Processing orders found"

		}



		UIActions.comment(
			"Found Processing orders: " + orders.size(),
			"Processing Orders Found"
		)



		// ===== FIRST ORDER =====

		WebElement targetCard = orders.get(0)



		// ===== REMOVE IFRAME OVERLAY =====

		UIActions.executeJavaScript(
			"""
			document.querySelectorAll('iframe').forEach(function(f){
				f.style.display='none';
				f.style.pointerEvents='none';
				f.style.visibility='hidden';
			});
			""",
			null,
			"Remove iframe overlay"
		)



		// ===== FIND ARROW INSIDE CARD =====

		WebElement arrow =
			targetCard.findElement(
				By.xpath(
				".//button[contains(@class,'zf-order-list-card__details-btn')]"
				)
			)



		// ===== CLICK ARROW =====

		UIActions.executeJavaScript(
			"arguments[0].scrollIntoView({block:'center'});",
			Arrays.asList(arrow),
			"Scroll Order Arrow"
		)



		UIActions.delay(
			1,
			"Wait Before Arrow Click"
		)



		UIActions.executeJavaScript(
			"arguments[0].click();",
			Arrays.asList(arrow),
			"Click Order Arrow"
		)



		UIActions.delay(
			3,
			"Wait Order Details"
		)



		// ===== 4. CANCEL ORDER =====


		TestObject cancelBtn = new TestObject()

		cancelBtn.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//button[.//span[contains(normalize-space(),'Cancel Order')]]"
		)



		UIActions.waitForElementVisible(
			cancelBtn,
			10,
			"Wait Cancel Button"
		)



		UIActions.scrollToElement(
			cancelBtn,
			5,
			"Scroll Cancel Button"
		)



		UIActions.click(
			cancelBtn,
			"Click Cancel Order"
		)



		// ===== 5. REASON DROPDOWN =====


		TestObject reasonDropdown = new TestObject()

		reasonDropdown.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//div[@role='combobox' and .//label[normalize-space()='Select reason']]"
		)



		UIActions.click(
			reasonDropdown,
			"Open Cancel Reason Dropdown"
		)



		// ===== 6. SELECT OTHER =====


		TestObject otherReason = new TestObject()

		otherReason.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//div[@role='option' and contains(.,'Other')]"
		)



		UIActions.click(
			otherReason,
			"Select Other Reason"
		)



		// ===== 7. ENTER REASON =====


		TestObject reasonBox = new TestObject()

		reasonBox.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//textarea | //textarea[contains(@class,'v-textarea')]"
		)



		UIActions.waitForElementVisible(
			reasonBox,
			10,
			"Wait Reason Text Area"
		)



		UIActions.setText(
			reasonBox,
			"testing team test",
			"Enter Cancel Reason"
		)



		// ===== 8. SUBMIT =====


		TestObject submitBtn = new TestObject()

		submitBtn.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//button[.//span[contains(normalize-space(),'Submit')]]"
		)



		UIActions.click(
			submitBtn,
			"Submit Cancel Request"
		)



		UIActions.waitForPageLoad(
			20,
			"Wait After Submit"
		)



		// ===== ASSERT CANCEL SUCCESS =====
		
TestObject successMessage = new TestObject('successMessage')
successMessage.addProperty(
    'xpath',
    ConditionType.EQUALS,
    "//*[contains(.,'Cancel order request submitted successfully') and not(*)]"
)

UIActions.waitForElementVisible(successMessage, 10)

String actualMessage = UIActions.getText(successMessage)

		/*TestObject successTitle = new TestObject()

		successTitle.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//h4[normalize-space()='Success']"
		)



		TestObject successMsg = new TestObject()

		successMsg.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//h4[normalize-space()='Success']/following-sibling::span"
		)



		UIActions.waitForElementVisible(
			successTitle,
			10,
			"Wait Success Title"
		)



		UIActions.verifyElementText(
			successTitle,
			"Success",
			"Verify Success Title"
		)



		UIActions.waitForElementVisible(
			successMsg,
			10,
			"Wait Success Message"
		)



		UIActions.verifyElementText(
			successMsg,
			"Cancel order request submitted successfully",
			"Verify Cancel Success Message"
		)

*/

		UIActions.comment(
			"✅ Order cancelled successfully",
			"Cancel Order Completed"
		)

	}

}