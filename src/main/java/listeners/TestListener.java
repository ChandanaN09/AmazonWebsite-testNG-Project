package listeners;

import base.BaseClass;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtil;
import utils.ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReport.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");

        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseClass) {
            BaseClass base = (BaseClass) currentClass;
            String screenshotPath = ScreenshotUtil.takeScreenshot(base.driver, result.getName() + "_PASS");
            test.get().addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test Failed: " + result.getThrowable());

        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseClass) {
            BaseClass base = (BaseClass) currentClass;
            String screenshotPath = ScreenshotUtil.takeScreenshot(base.driver, result.getName() + "_FAIL");
            test.get().addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test Skipped");

        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseClass) {
            BaseClass base = (BaseClass) currentClass;
            String screenshotPath = ScreenshotUtil.takeScreenshot(base.driver, result.getName() + "_SKIPPED");
            test.get().addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // generate the report
    }
}
