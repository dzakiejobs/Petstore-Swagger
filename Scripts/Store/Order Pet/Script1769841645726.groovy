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

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

int id = 1

String petId = 1

String quantity = 1

String shipDate = '2026-01-31T06:34:06.181Z'

String status = 'placed'

boolean complete = 'true'

response = WS.sendRequest(findTestObject('Object Repository/Store/OrderPet', [('id') : id, ('petId') : petId, ('quantity') : quantity
            , ('shipDate') : shipDate, ('status') : status, ('complete') : complete]))

WS.comment(response.getResponseBodyContent())

response = WS.sendRequest(findTestObject('Object Repository/Store/FindOrderByID', [('id') : id]))

WS.comment(response.getResponseBodyContent())

JsonSlurper parser = new JsonSlurper()

Map parsed = parser.parseText(response.getResponseBodyContent())

String validateId = parsed.id.toString()

WS.verifyMatch(validateId, id.toString(), false)

String validatePetId = parsed.petId

WS.verifyMatch(validatePetId, petId, false)

String validateQuantity = parsed.quantity

WS.verifyMatch(validateQuantity, quantity, false)

String validateShipDate = parsed.shipDate.toString().replace('+0000', 'Z')

WS.verifyMatch(validateShipDate, shipDate, false)

String validateStatus = parsed.status

WS.verifyMatch(validateStatus, status, false)

boolean validateComplete = parsed.complete

WS.verifyEqual(validateComplete, complete)