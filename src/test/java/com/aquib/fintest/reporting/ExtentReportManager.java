
package com.aquib.fintest.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportManager {

    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getInstance() {

        if (extentReports == null) {

            String reportPath = "target/extent-reports/ExtentReport.html";

            File reportDirectory = new File("target/extent-reports/");

            if (!reportDirectory.exists()) {
                reportDirectory.mkdirs();
            }

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle("FinTest Automation Report");

            sparkReporter.config().setReportName("FinTest - Banking UI & API Automation");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            extentReports.setSystemInfo("Project", "FinTest");
            extentReports.setSystemInfo("Framework", "Selenium + Cucumber + REST Assured");
            extentReports.setSystemInfo("Execution", "TestNG");
        }

        return extentReports;
    }

    public static synchronized void flush() {

        if (extentReports != null) {
            extentReports.flush();
        }
    }
}