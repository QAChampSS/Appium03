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
import io.appium.java_client.AppiumBy;


public class LetsShop {

	@Test
	public void LetsShopTest() throws MalformedURLException, URISyntaxException, InterruptedException
	
	{
		//Appium code
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("emulator-5554");
		options.setApp("C://Workspace//AppiumV01//src//test//java//resources//General-Store.apk");
		
	
		AndroidDriver driver  = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL() , options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// 4 main identifiers in Appium are-xpath, id, classname, accessibilityId and androidUIAutomator
		
		 // String homePage=driver.findElement(By.
		 // xpath("//android.widget.TextView[@text=\"Your Name\"]")).getText();
		  //System.out.println(homePage);
		  
		  
		  //Assert.assertEquals(homePage, "Your Name");
		 		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/nameField\")")).sendKeys("Smita");
		 		Thread.sleep(3000);
		 		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/radioFemale\")")).click(); 
		 		Thread.sleep(3000);
		 		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")")).click();
		 		String products = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/toolbar_title\")")).getText();
		 		System.out.println(products);
		 		Assert.assertEquals(products, "Products");
		 				
		driver.quit ();
	}
	
	
	

}
