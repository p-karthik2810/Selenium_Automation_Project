package testScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.ShoppersStack_GenericUtility.BaseTest;
import com.ShoppersStack_POM.AddressForm_Page;
import com.ShoppersStack_POM.MyAddress_Page;
import com.ShoppersStack_POM.MyProfile_Page;

public class TC_01_VerifyUserAbleToAddAddressOrNot_Test extends BaseTest {
	@Test
	public void addAddress() throws InterruptedException, IOException {
		Thread.sleep(3000);
		homepage.getAccountSettingBtn().click();
		homepage.getMyProfileBtn().click();

		MyProfile_Page myProfile = new MyProfile_Page(driver);
		myProfile.getMyAddressBtn().click();

		MyAddress_Page myAddress = new MyAddress_Page(driver);
		myAddress.getAddAddressBtn().click();

		AddressForm_Page addressForm = new AddressForm_Page(driver);
		addressForm.getOfzRadioBtn().click();
		addressForm.getNameTxtFld().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 0));
		addressForm.getHouseTxtFld().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 1));
		addressForm.getSteertTxtFld().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 2));
		addressForm.getLandmarkTxtFld().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 3));

		webdriverutility.selecyByValue(addressForm.getCountryDrpDwn(), fileutility.readDataFromPropertyFile("Country"));
		webdriverutility.selecyByValue(addressForm.getStateDrpDwn(), fileutility.readDataFromPropertyFile("State"));
		webdriverutility.selecyByValue(addressForm.getCityDrpDwn(), fileutility.readDataFromPropertyFile("City"));
		//Thread.sleep(4000);
		addressForm.getPincodeTxtFld().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 4));
		addressForm.getPhnNumberTxtFld().sendKeys(fileutility.readDataFromExcelFile("sheet1", 1, 5));
		addressForm.getAddresstxtFld().click();

		homepage.getCloseBtn().click();

		Thread.sleep(3000);
		webdriverutility.captureWebPageScreenshot(driver);

	}

}
