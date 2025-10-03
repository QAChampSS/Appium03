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

public class AddToCart {

	@Test
	public void AddToCartTest() throws MalformedURLException, URISyntaxException, InterruptedException

	{
		// Appium code

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("emulator-5554");
		options.setApp("C://Workspace//AppiumV01//src//test//java//resources//General-Store.apk");

		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/nameField\")"))
				.sendKeys("Smita");
		Thread.sleep(3000);
		driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")"))
				.click();

		// code for add to cart
		// Scroll to Jordon Shoe
		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true))" + ".scrollTextIntoView(\"Jordan 6 Rings\")"));

		// Get the count of items on that page
		int productCount = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();

		// loop for all the items on current page
		for (int i = 0; i < productCount; i++) {
			String productName = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i)
					.getText();

			if (productName.equalsIgnoreCase("Jordan 6 Rings"))

			{
				driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
			}
		}

		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		String lastPageProduct = driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
		System.out.println(lastPageProduct);
		Assert.assertEquals(lastPageProduct, "Jordan 6 Rings");

		driver.quit();
	}

}
