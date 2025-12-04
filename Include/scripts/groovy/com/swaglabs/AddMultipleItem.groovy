package com.swaglabs
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By
import org.openqa.selenium.Keys

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import cucumber.api.java.en.And
import cucumber.api.java.en.Given
import cucumber.api.java.en.Then
import cucumber.api.java.en.When



class AddMultipleItem {

	static def testObject(String xpath) {
		TestObject obj = new TestObject().addProperty('xpath', ConditionType.EQUALS, xpath)

		return obj
	}

	/**
	 * The step definitions below match with Katalon sample Gherkin steps
	 */

	@Then("Click multiple item")
	def multipleitem() {

		List <WebElement> jumlahdata = WebUI.findWebElements(testObject('(//div[@class="inventory_item_price"])'), 6)

		for (int i = 1; i<= jumlahdata.size(); i++) {

			String rawangka = WebUI.getText(testObject(("(//div[@class='inventory_item_price'])[$i]")))

			String hilangdolar = rawangka.replace("\$","")

			int cleanangka = hilangdolar.toFloat().toInteger()

			if(cleanangka > 10){

				WebUI.click(testObject("(//div[@class='inventory_item_price' and contains(normalize-space(), '"+ cleanangka.toString()+"')]/following-sibling::button[normalize-space()='Add to cart'])[1]"))
			}

			WebUI.delay(1)
		}
	}

	@Then("I click shopping cart icon")
	def clickshoppingcart() {
		WebUI.click(findTestObject('SwagLabs/ProductPage/ShoppingCart'))
	}

	@Then("I click check out button")
	def checkout() {
		WebUI.click(findTestObject('SwagLabs/ShoppingCartPage/COBtn'))
	}

	@When("I Input (.*) (.*) and (.*)")
	def inputpersonalinformation(String Fname, Lname, ZipCode) {
		WebUI.sendKeys(findTestObject('SwagLabs/PersonalInformation/FnameFields'), Fname)
		WebUI.sendKeys(findTestObject('SwagLabs/PersonalInformation/LnameFields'), Lname)
		WebUI.sendKeys(findTestObject('SwagLabs/PersonalInformation/ZipFields'), ZipCode)
	}

	@Then("I click continue button")
	def conbutton() {
		WebUI.click(findTestObject('SwagLabs/PersonalInformation/ContinueBTN'))
	}

	@Then("I click finish button")
	def finishbtnn() {
		WebUI.click(findTestObject('SwagLabs/COOverview/FinishBtn'))
		WebUI.closeBrowser()
	}
}