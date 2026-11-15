package cart

import framework.UIActions
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.*
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import com.kms.katalon.core.logging.KeywordLogger

class CartUtils {

    @Keyword
    def verifySubtotalCorrect() {

        KeywordLogger log = new KeywordLogger()

        UIActions.delay(3)

        //////////////////////////////////////////////////////
        // STEP 1: GET CART ITEMS
        //////////////////////////////////////////////////////

        TestObject itemsObj = new TestObject()
        itemsObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//div[contains(@class,'cart-item') and not(contains(@class,'Saved'))]"
        )

        List<WebElement> itemsRaw = UIActions.findWebElements(itemsObj, 20)

        Set<String> seen = new HashSet()
        List<WebElement> items = []

        for (WebElement item : itemsRaw) {

            String signature = ""

            try {
                signature = item.findElement(
                    By.xpath(".//div[contains(@class,'cart-item__product-price')]")
                ).getText()
            } catch (Exception e) {
                signature = item.getText()
            }

            signature = signature.replaceAll("\\s+", "").trim()

            if (!seen.contains(signature)) {
                seen.add(signature)
                items.add(item)
            }
        }

        log.logInfo("🧾 RAW ITEMS FOUND = " + itemsRaw.size())
        log.logInfo("🧾 UNIQUE ITEMS    = " + items.size())

        assert items.size() > 0 : "❌ No cart items found"

        //////////////////////////////////////////////////////
        // STEP 2: SUM (PRICE × QTY)
        //////////////////////////////////////////////////////

        double sum = 0
        int index = 1

        for (WebElement item : items) {

            List<WebElement> priceEls = item.findElements(
                By.xpath(
                    ".//span[contains(@class,'d-block') and contains(text(),'EGP')] | " +
                    ".//div[contains(@class,'cart-item__product-price')]//span[1]"
                )
            )

            WebElement priceEl = priceEls.find { it.isDisplayed() }

            if (priceEl == null) {
                log.logInfo("⚠️ Price not found for item " + index)
                continue
            }

            String txt = priceEl.getText()

            if (txt == null || txt.trim().isEmpty()) {
                txt = priceEl.getAttribute("textContent")
            }

            String priceText = txt.replaceAll("[^0-9.]", "").trim()

            if (priceText.isEmpty()) {
                log.logInfo("⚠️ Empty price for item " + index)
                continue
            }

            double price = Double.parseDouble(priceText)

            int qty = 1

            List<WebElement> qtyEls = item.findElements(
                By.xpath(".//span[contains(@class,'quantity')]")
            )

            WebElement qtyEl = qtyEls.find { it.isDisplayed() }

            if (qtyEl != null) {
                qty = Integer.parseInt(qtyEl.getText().replaceAll("[^0-9]", ""))
            }

            double itemTotal = price * qty
            sum += itemTotal

            log.logInfo("ITEM " + index +
                " | PRICE=" + price +
                " | QTY=" + qty +
                " | TOTAL=" + itemTotal +
                " | SUM=" + sum)

            index++
        }

        log.logInfo("🧮 FINAL SUM = " + sum)

        assert sum > 0 : "❌ SUM still 0"

        //////////////////////////////////////////////////////
        // STEP 3: SUBTOTAL
        //////////////////////////////////////////////////////

        TestObject subtotalObj = new TestObject()
        subtotalObj.addProperty(
            "xpath",
            ConditionType.EQUALS,
            "//div[contains(@class,'cart-summary')]//*[contains(text(),'EGP')]"
        )

        UIActions.waitForElementVisible(subtotalObj, 15)

        String subtotalText = UIActions.getText(subtotalObj)
                .replaceAll("[^0-9.]", "")
                .trim()

        double subtotal = Double.parseDouble(subtotalText)

        log.logInfo("🧾 SUBTOTAL = " + subtotal)

        //////////////////////////////////////////////////////
        // STEP 4: VALIDATION
        //////////////////////////////////////////////////////

        double diff = Math.abs(sum - subtotal)

        log.logInfo("====================================================")
        log.logInfo("TOTAL SUM   = " + sum)
        log.logInfo("SUBTOTAL    = " + subtotal)
        log.logInfo("DIFF        = " + diff)
        log.logInfo("====================================================")

        assert diff < 1.0 :
            "❌ Mismatch SUM=" + sum + " SUBTOTAL=" + subtotal
    }
}