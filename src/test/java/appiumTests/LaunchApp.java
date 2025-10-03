package appiumTests;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;  
import io.appium.java_client.android.options.UiAutomator2Options;


public class LaunchApp {

	@Test
	public void LaunchAppTest() throws MalformedURLException, URISyntaxException
	
	{
		//Appium code
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("emulator-5554");
		options.setApp("C://Workspace//AppiumV01//src//test//java//resources//General-Store.apk");
		
	
		AndroidDriver driver  = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL() , options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// 4 main identifiers in Appium are-xpath, id, classname, accessibilityId and androidUIAutomator
		String homePage=driver.findElement(By.xpath("//android.widget.TextView[@text=\"Your Name\"]")).getText();
		System.out.println(homePage);
		
		
		Assert.assertEquals(homePage, "Your Name");
		
		driver.quit ();
	}
	
	
	

}
