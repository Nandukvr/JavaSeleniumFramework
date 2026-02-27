package tests;

import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import utils.Extentmanager;
import utils.DriverManager;

public class BaseTest {
	 protected ExtentReports extent;
	    protected ExtentTest test;

	    @BeforeSuite
	    public void setupReport() {
	        extent = Extentmanager.getInstance();
	    }

	    @BeforeMethod
	    public void setup() {
	        DriverManager.initDriver();
	    }

	    @AfterMethod
	    public void tearDown() {
	        DriverManager.quitDriver();
	    }

	    @AfterSuite
	    public void flushReport() {
	        extent.flush();
	    }
}
