
package com.aquib.fintest.reporting;

import com.aquib.fintest.api.tests.ApiTest;
import com.aventstack.extentreports.ExtentTest;
import org.testng.IExecutionListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ApiTestListener implements ITestListener, IExecutionListener {

    private final Map<ITestResult, ExtentTest> apiTests =
            new ConcurrentHashMap<>();

    @Override
    public void onTestStart(ITestResult result) {

        // Capture only API tests.
        if (result.getTestClass().getRealClass() != ApiTest.class) {
            return;
        }

        String methodName = result.getMethod().getMethodName();

        ExtentTest extentTest =
                ExtentReportManager.getInstance()
                        .createTest("API - " + methodName);

        apiTests.put(result, extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest extentTest = apiTests.remove(result);

        if (extentTest != null) {
            extentTest.pass("API test passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest extentTest = apiTests.remove(result);

        if (extentTest != null) {

            extentTest.fail("API test failed");

            if (result.getThrowable() != null) {
                extentTest.fail(result.getThrowable());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest extentTest = apiTests.remove(result);

        if (extentTest != null) {
            extentTest.skip("API test skipped");
        }
    }

    @Override
    public void onExecutionFinish() {

        // Called after the complete TestNG execution.
        ExtentReportManager.flush();
    }
}
