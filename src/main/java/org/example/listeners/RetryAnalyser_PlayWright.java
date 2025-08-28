package org.example.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyser_PlayWright implements IRetryAnalyzer {

	private int start=0;
	private final int  max =2;
	
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		
		
		if (start<max) {
			start++;
			return true;	
		}
		return false;
	}

}
