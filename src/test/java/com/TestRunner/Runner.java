package com.TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources/Features", // make sure the folder name matches exactly
		glue = {"com.Stepdefinitions"},           // package containing your step definitions
		tags = "@Test",                            // only scenarios with @test will run
		plugin = {
				"pretty",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" // fixed syntax
		},
		monochrome = true
)
public class Runner { }
