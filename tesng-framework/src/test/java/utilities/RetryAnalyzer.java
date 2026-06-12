package utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class RetryAnalyzer implements IRetryAnalyzer{
int count=0;

public boolean retry(ITestResult result) {
	// TODO Auto-generated method stub
	if(count<2)
	{
		count++;
		return true;
	}
	return false;
}

}
