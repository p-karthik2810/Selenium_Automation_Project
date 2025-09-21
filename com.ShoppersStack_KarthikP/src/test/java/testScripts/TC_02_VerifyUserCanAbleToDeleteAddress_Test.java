package testScripts;

import java.io.IOException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import com.ShoppersStack_GenericUtility.BaseTest;
import com.ShoppersStack_POM.MyAddress_Page;
import com.ShoppersStack_POM.MyProfile_Page;

public class TC_02_VerifyUserCanAbleToDeleteAddress_Test extends BaseTest {

	@Test
	public void deleteAddress() throws InterruptedException, IOException {
		Thread.sleep(2000);
		homepage.getAccountSettingBtn().click();
		homepage.getMyProfileBtn().click();

		MyProfile_Page myProfile = new MyProfile_Page(driver);
		myProfile.getMyAddressBtn().click();
		MyAddress_Page myaddress = new MyAddress_Page(driver);
		Thread.sleep(2000);
		myaddress.getDltBtn().click();
		myaddress.getYesBtn().click();
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
		webdriverutility.captureWebPageScreenshot(driver);

	}
}
