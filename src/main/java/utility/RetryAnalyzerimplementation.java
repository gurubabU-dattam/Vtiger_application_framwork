package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerimplementation implements IRetryAnalyzer {

	int count=0;
	int maxCount=4;
	
	@Override
	public boolean retry(ITestResult result) {
		while(count<=maxCount) {
			count++;
			return true;
		}
		return false;
	}

}
