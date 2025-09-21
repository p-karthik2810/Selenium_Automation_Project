package com.ShoppersStack_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressForm_Page {

	public AddressForm_Page(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="Office")
	private WebElement ofzRadioBtn;
	
	@FindBy(id="Name")
	private WebElement NameTxtFld;
	
	@FindBy(id="House/Office Info")
	private WebElement HouseTxtFld;
	
	@FindBy(id="Street Info")
	private WebElement SteertTxtFld;
	
	@FindBy(id="Landmark")
	private WebElement LandmarkTxtFld;
	
	@FindBy(id="Country")
	private WebElement CountryDrpDwn;
	
	@FindBy(id="State")
	private WebElement StateDrpDwn;
	
	@FindBy(id="City")
	private WebElement CityDrpDwn;
	
	@FindBy(id="Pincode")
	private WebElement PincodeTxtFld;
	
	
	@FindBy(id="Phone Number")
	private WebElement PhnNumberTxtFld;
	
	
	@FindBy (id="addAddress")
	private WebElement AddresstxtFld;


	public WebElement getOfzRadioBtn() {
		return ofzRadioBtn;
	}


	public WebElement getNameTxtFld() {
		return NameTxtFld;
	}


	public WebElement getHouseTxtFld() {
		return HouseTxtFld;
	}


	public WebElement getSteertTxtFld() {
		return SteertTxtFld;
	}


	public WebElement getLandmarkTxtFld() {
		return LandmarkTxtFld;
	}


	public WebElement getCountryDrpDwn() {
		return CountryDrpDwn;
	}


	public WebElement getStateDrpDwn() {
		return StateDrpDwn;
	}


	public WebElement getCityDrpDwn() {
		return CityDrpDwn;
	}


	public WebElement getPincodeTxtFld() {
		return PincodeTxtFld;
	}


	public WebElement getPhnNumberTxtFld() {
		return PhnNumberTxtFld;
	}


	public WebElement getAddresstxtFld() {
		return AddresstxtFld;
	}
	
	
}
