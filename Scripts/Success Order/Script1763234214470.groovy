import javax.xml.bind.annotation.XmlElementDecl.GLOBAL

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


WebUI.sendKeys(findTestObject('SwagLabs/Login/Username_Fields'), Username)
WebUI.takeScreenshot()

WebUI.sendKeys(findTestObject('SwagLabs/Login/Password_Fields'), Password)
WebUI.takeScreenshot()

WebUI.click(findTestObject('SwagLabs/Login/LoginBtn'))
WebUI.takeScreenshot()

WebUI.waitForElementVisible(findTestObject('SwagLabs/ProductPage/BurgerBtn'), 2)
WebUI.takeScreenshot()

WebUI.click(findTestObject('SwagLabs/ProductPage/atc backpack'))
WebUI.takeScreenshot()

WebUI.click(findTestObject('SwagLabs/ProductPage/atc bike light'))
WebUI.takeScreenshot()

WebUI.click(findTestObject('SwagLabs/ProductPage/ShoppingCart'))
WebUI.takeScreenshot()

WebUI.click(findTestObject('SwagLabs/ShoppingCartPage/COBtn'))
WebUI.takeScreenshot()

	
WebUI.sendKeys(findTestObject('SwagLabs/PersonalInformation/FNameFields'), FName)
WebUI.takeScreenshot()
	
	
WebUI.sendKeys(findTestObject('SwagLabs/PersonalInformation/LNameFields'), LName)
WebUI.takeScreenshot()
	
	
WebUI.sendKeys(findTestObject('SwagLabs/PersonalInformation/ZipFields'), ZipCode)
WebUI.takeScreenshot()
	

WebUI.click(findTestObject('SwagLabs/PersonalInformation/ContinueBTN'))
WebUI.takeScreenshot()

	
WebUI.click(findTestObject('SwagLabs/COOverview/FinishBtn'))
WebUI.takeScreenshot()
