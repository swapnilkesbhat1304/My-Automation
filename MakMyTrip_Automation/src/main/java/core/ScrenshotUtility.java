package core;

import java.io.File;
import java.rmi.AccessException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class ScrenshotUtility {
	
	public static String captureScreenshot(WebDriver driver, String scenarioName) {
		
		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		  String fileName = scenarioName.replaceAll(" ", "_")
	                + "_" + timestamp + ".png";	
		  String filePath = "C:\\Users\\ASUS\\git\\My-Automation\\MakMyTrip_Automation\\Screenshot" + fileName;
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(src, new File(filePath));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return filePath;
		
	}

	
	}
		
	


