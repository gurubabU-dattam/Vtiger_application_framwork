package utility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listenersimplamentation implements ITestListener{
	
//	private static final String ExtentSparkReport report = null;
	Javautility juti =new Javautility();
	String datetime=juti.getCalenderDeatiles("dd-MM-yyyy HH-mm-ss");
	ExtentReports report;
	ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+"ontestmethod");
		
		Reporter.log(methodname+"test method started");
		
		/*loggion every test methods in the extent report*/
		test = report.createTest(methodname);
				
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+"onTestsucess method");
		
		Reporter.log(methodname+"ontestsucess method started");
		
		/*logion the status as pass for test method passed*/
		test.log(Status.PASS,methodname+"test method sucessfully excuated");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+"test method failed");
		
		Reporter.log(methodname+"test method failed");
		
		/*loggion the status as failed for terst method failed*/
		test.log(Status.FAIL, methodname+"test method failed");
		
		/*logion the status as failed for test method failed*/
		test.log(Status.INFO,result.getThrowable());
		
		
		/*tack screenshort from the failure*/
		
		String screenshortname=methodname+"-"+datetime;
		Seleneamutility suti=new Seleneamutility();
		try {
			String path = suti.Screnshotwebpage(BaseClass.sDriver, screenshortname);
			/*atached screenshot for test failed*/
			test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+"test method skiped");
		
		Reporter.log(methodname+"ontestfailure method started");
		
		/*loggion the status as skiped for the test methos*/
		test.log(Status.SKIP,methodname+"test metod skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("suit excuation stat");
		
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\testReport\\ExtendsReports"+datetime+".html");
		reporter.config().setDocumentTitle("Qa report ");
		reporter.config().setReportName("Vtiger report");
		reporter.config().setTheme(Theme.DARK);
		
		//generate an empty report
		report= new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("Basic url","htpps://localhost8888");
		report.setSystemInfo("Basic os","Windows");
		report.setSystemInfo("testEngineer","Guru");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("suit excuation finished");
		report.flush();
	}

}
