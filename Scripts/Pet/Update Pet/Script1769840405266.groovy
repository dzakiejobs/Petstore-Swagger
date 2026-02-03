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

int categoryid = 9

String categoryname = 'dog'

String petname = 'mial'

String photourl = 'https/example/mial.jpg'

int tagid = 9

String tagname = 'strong'

String status = 'available'

response = WS.sendRequest(findTestObject('Object Repository/Pet/UpdatePet', [('id') : id, ('categoryid') : categoryid, ('categoryname') : categoryname
			, ('petname') : petname, ('photourl') : photourl, ('tagid') : tagid, ('tagname') : tagname, ('status') : status]))

WS.comment(response.getResponseBodyContent())

JsonSlurper parser = new JsonSlurper()

Map parsed = parser.parseText(response.getResponseBodyContent())

String validateId = parsed.id.toString()

WS.verifyMatch(validateId, id.toString(), false)

String validateCategoryId = parsed.category.id.toString()

WS.verifyMatch(validateCategoryId, categoryid.toString(), false)

String validateCategoryName = parsed.category.name

WS.verifyMatch(validateCategoryName, categoryname, false)

String validatePetName = parsed.name

WS.verifyMatch(validatePetName, petname, false)

String validatePhotoUrls = parsed.photoUrls[0]

WS.verifyMatch(validatePhotoUrls, photourl, false)

String validateTagId = parsed.tags[0].id.toString()

WS.verifyMatch(validateTagId, tagid.toString(), false)

String validateTagName = parsed.tags[0].name

WS.verifyMatch(validateTagName, tagname, false)

String validateStatus = parsed.status

WS.verifyMatch(validateStatus, status, false)