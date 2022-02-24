package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="classpath:/features",
		glue="com.step_definitions",
		dryRun = false,
		monochrome = true,	
		publish = true,
		plugin = {"rerun:target/failed_scenarios.txt",
				"html:target/html-cucumber-reports.html",
				"json:target/cucumber-reports/report.json",
				"junit:target/cucumber-reports/report.xml",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm",
				//"pretty",
				"usage"}
		)
public class TestRunner {

}
