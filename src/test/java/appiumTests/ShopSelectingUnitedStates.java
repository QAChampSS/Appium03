package appiumTests;

/*Test Case:
Launch the app
select the country from dropdown 
enter first name
Click let's shop
*/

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

public class ShopSelectingUnitedStates {

	@Test
	public void ShopSelectingUnitedStatesTest() throws MalformedURLException, URISyntaxException, InterruptedException

	{
		// Appium code

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("emulator-5554");
		options.setApp("C://Workspace//AppiumV01//src//test//java//resources//General-Store.apk");

		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 4 main identifiers in Appium are-xpath, id, classname, accessibilityId and
		// androidUIAutomator

		// Scroll to the United States from dropdown
		// (A) Safer UiScrollable string with explicit scrollable container
		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true))" + ".scrollTextIntoView(\"United States\")"));
		/*
		 * //Explanation: Breaking it down
		 * 
		 * AppiumBy.androidUIAutomator(...) → Run a raw UiAutomator (Android-native)
		 * query.
		 * 
		 * new UiScrollable(...) → Create a scrollable container (list, view, etc.).
		 * 
		 * new UiSelector().scrollable(true) → Identify that container as scrollable.
		 * 
		 * .scrollTextIntoView("United States") → Scroll until the text United States
		 * appears.
		 * 
		 * driver.findElement(...) → Execute the query and return the element found.
		 * 
		 * 👉 In plain English: “Scroll through a list until ‘United States’ is visible,
		 * then grab that element.”
		 */

		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"United States\")")).click();

		Thread.sleep(3000);
		// code for entering name
		driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/nameField\")"))
				.sendKeys("Smita");
		Thread.sleep(3000);
		driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")"))
				.click();
		String products = driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/toolbar_title\")"))
				.getText();
		System.out.println(products);
		Assert.assertEquals(products, "Products");

		driver.quit();
	}

}
