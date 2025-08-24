package testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import Basepackage.Baseclass;
import pagepackage.Pageclass;

public class Testclass extends Baseclass{
	@Test
	public void santamonicaTest() throws IOException {
		Pageclass ob=new Pageclass(driver);
		ob.closePopup();
		ob.titleVerification();
		ob.findmycourse();
		ob.mouseHover();
		ob.enquirenow();
		ob.contactus();
		ob.fillform("Abc", "abc@yopmail.com", "1234567890", "Enquiry", "Hi");
	}

}
