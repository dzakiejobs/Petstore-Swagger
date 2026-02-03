import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import javax.xml.ws.Response as Response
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
import groovy.json.JsonSlurper as JsonSlurper
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

int id = 3

String username = 'ddtest'

String firstName = 'dede'

String lastName = 'zakie'

String email = 'dzakiejobs@gmail.com'

String password = 'Alfa123'

String phone = '087896924617'

response = WS.sendRequest(findTestObject('Object Repository/User/CreateUser', [('id') : id, ('username') : username, ('firstName') : firstName
            , ('lastName') : lastName, ('email') : email, ('password') : password, ('phone') : phone]))

WS.comment(response.getResponseBodyContent())

response = WS.sendRequest(findTestObject('Object Repository/User/FindbyUsername', [('username') : username]))

WS.comment(response.getResponseBodyContent())

JsonSlurper parser = new JsonSlurper()

Map parsed = parser.parseText(response.getResponseBodyContent())

String validateId = parsed.id.toString()

WS.verifyMatch(validateId, id.toString(), false)

String validateUsername = parsed.username

WS.verifyMatch(validateUsername, username, false)

String validatefirstName = parsed.firstName

WS.verifyMatch(validatefirstName, firstName, false)

String validatelastName = parsed.lastName

WS.verifyMatch(validatelastName, lastName, false)

String validateEmail = parsed.email

WS.verifyMatch(validateEmail, email, false)

String validatePassword = parsed.password

WS.verifyMatch(validatePassword, password, false)

String validatePhone = parsed.phone

WS.verifyMatch(validatePhone, phone, false)