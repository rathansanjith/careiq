package com.TestRunner.java;

import org.junit.AfterClass;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.BaseClass.Baseclass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/com.Feature/Careiq.feature",
				glue = "stepdefinition",
				dryRun = !true,
				plugin = { "pretty", "html:target/cucumber-report.html", },
				monochrome = true
						
		)

public class TestRunner extends Baseclass  {

	@BeforeClass
	public static void setup() {
		LaunchBrowser();
	}
	
	//@AfterClass
	//public static void teardown() {	
		//QuitBrowser();
		
	//}
}

