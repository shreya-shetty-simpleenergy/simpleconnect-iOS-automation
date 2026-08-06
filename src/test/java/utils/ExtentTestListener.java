package utils;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        if (result.getInstance() instanceof BaseTest) {
            return;
        }
        ExtentReports extent = ExtentManager.getInstance();
        TEST.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (result.getInstance() instanceof BaseTest) {
            return;
        }
        if (TEST.get() != null) {
            TEST.get().pass("Test passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (result.getInstance() instanceof BaseTest) {
            return;
        }
        if (TEST.get() != null) {
            TEST.get().fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (result.getInstance() instanceof BaseTest) {
            return;
        }
        if (TEST.get() != null) {
            TEST.get().skip("Test skipped");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flushAll();
    }
}
