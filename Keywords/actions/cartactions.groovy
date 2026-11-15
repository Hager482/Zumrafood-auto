package actions

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import framework.UIActions

import org.openqa.selenium.WebElement
import org.openqa.selenium.By

import java.util.Random
import java.util.Arrays


class CartActions {


	@Keyword
	def addRandomItemsAndVerifyCart(
			String addBtnPath,
			String cartCountPath,
			int itemsToAdd) {


		// ===== BEFORE COUNT =====
		String beforeText = UIActions.getText(
				findTestObject(cartCountPath),
				"Get Cart Count Before"
		)

		int before = beforeText.isInteger() ? beforeText.toInteger() : 0


		// ===== GET BUTTONS =====
		List<WebElement> buttons =
				UIActions.findWebElements(
					findTestObject(addBtnPath),
					10
				)


		assert buttons.size() > 0 : "No Add To Cart buttons found"



		Random rand = new Random()


		// ===== ADD ITEMS =====
		for(int i = 0; i < itemsToAdd; i++) {


			int index = rand.nextInt(buttons.size())

			WebElement btn = buttons.get(index)



			UIActions.executeJavaScript(
				"arguments[0].scrollIntoView(true);",
				Arrays.asList(btn),
				"Scroll To Add Button"
			)



			UIActions.delay(
				1,
				"Wait After Scroll"
			)



			UIActions.executeJavaScript(
				"arguments[0].click();",
				Arrays.asList(btn),
				"Click Add To Cart"
			)



			UIActions.delay(
				2,
				"Wait After Add"
			)

		}



		// ===== AFTER COUNT =====
		String afterText = UIActions.getText(
				findTestObject(cartCountPath),
				"Get Cart Count After"
		)


		int after = afterText.isInteger() ? afterText.toInteger() : 0



		UIActions.verifyEqual(
				after,
				before + itemsToAdd,
				"Verify Cart Count Increased"
		)



		UIActions.waitForPageLoad(
				10,
				"Wait Cart Update"
		)

	}



	@Keyword
	def increaseQty(TestObject cartCountObj, int qty) {


		String beforeText =
				UIActions.getText(
					cartCountObj,
					"Get Cart Count Before Increase"
				)
				.replaceAll("[^0-9]", "")



		int before = beforeText ? beforeText.toInteger() : 0



		TestObject itemsObj = new TestObject()

		itemsObj.addProperty(
				"xpath",
				ConditionType.EQUALS,
				"//div[contains(@class,'cart-item')]"
		)



		List<WebElement> items =
				UIActions.findWebElements(
					itemsObj,
					10
				)



		boolean clicked = false



		for(WebElement item : items) {



			List<WebElement> buttons =
					item.findElements(
						By.xpath(
						".//button[contains(@class,'cart-item-count-btn')]"
						)
					)



			if(buttons.size() < 2)
				continue



			WebElement plusBtn = buttons.get(1)



			String cls = plusBtn.getAttribute("class")



			if(cls.contains("disabled"))
				continue



			try {


				UIActions.executeJavaScript(
					"arguments[0].scrollIntoView(true);",
					Arrays.asList(plusBtn),
					"Scroll Plus Button"
				)



				for(int i=0;i<qty-1;i++) {


					UIActions.executeJavaScript(
						"arguments[0].click();",
						Arrays.asList(plusBtn),
						"Click Plus Button"
					)


					UIActions.delay(
						1,
						"Wait Quantity Update"
					)

				}



				clicked = true

				break


			}catch(Exception e){

				continue
			}

		}



		UIActions.verifyEqual(
				clicked,
				true,
				"Verify Plus Button Clicked"
		)



		UIActions.delay(
				2,
				"Wait Cart Update"
		)



		String afterText =
				UIActions.getText(
					cartCountObj,
					"Get Cart Count After Increase"
				)
				.replaceAll("[^0-9]","")



		int after = afterText ? afterText.toInteger() : 0



		UIActions.verifyEqual(
				after,
				before + (qty-1),
				"Verify Quantity Increased"
		)

	}




	@Keyword
	def decreaseQty(
			TestObject minusBtn,
			TestObject cartCountObj,
			int qty) {



		String beforeText =
				UIActions.getText(
					cartCountObj,
					"Get Cart Count Before Decrease"
				)
				.replaceAll("[^0-9]","")



		int before = beforeText ? beforeText.toInteger() : 0



		UIActions.waitForElementClickable(
				minusBtn,
				10,
				"Wait Minus Button"
		)



		WebElement el =
				UIActions.findWebElement(
					minusBtn,
					10
				)



		for(int i=0;i<qty;i++) {


			UIActions.executeJavaScript(
				"arguments[0].click();",
				Arrays.asList(el),
				"Click Minus Button"
			)


			UIActions.delay(
				1,
				"Wait Quantity Decrease"
			)

		}



		UIActions.delay(
			2,
			"Wait Cart Update"
		)



		String afterText =
				UIActions.getText(
					cartCountObj,
					"Get Cart Count After Decrease"
				)
				.replaceAll("[^0-9]","")



		int after = afterText ? afterText.toInteger() : 0



		UIActions.verifyEqual(
				after,
				before - qty,
				"Verify Quantity Decreased"
		)

	}




}