package com.bcpraha.prj.sdbp.bl.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * <p>
 * Title: {@link BCcTestListener}
 * </p>
 * <p>
 * Description: Invoked after the test class is instantiated and before any configuration method is
 * called.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 4.1.2011 14:16:18
 * @version $Rev:$
 */
public class BCcTestListener implements ITestListener {

	private final Logger logger = LoggerFactory.getLogger(BCcTestListener.class);

	@Override
	public void onStart(ITestContext aContext) {
		BCsSystemPropertyHelper.setSystemProperties();
	}

	@Override
	public void onTestStart(ITestResult aResult) {
		logger.debug("onTestStart: " + aResult.getTestClass().getName() + "." + aResult.getName());
	}

	@Override
	public void onTestSuccess(ITestResult aResult) {
		logger.debug("onTestSuccess: " + aResult.getTestClass().getName() + "." + aResult.getName());
	}

	@Override
	public void onTestFailure(ITestResult aResult) {
		logger.debug("onTestFailure: " + aResult.getTestClass().getName() + "." + aResult.getName());
	}

	@Override
	public void onTestSkipped(ITestResult aResult) {
		logger.debug("onTestSkipped: " + aResult.getTestClass().getName() + "." + aResult.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult aResult) {

	}

	@Override
	public void onFinish(ITestContext aContext) {

//		IResultMap resultMap = aContext.getFailedTests();
//		logFailures(resultMap);
//		resultMap = aContext.getFailedConfigurations();
//		logFailures(resultMap);
	}

//	private void logFailures(IResultMap aResultMap) {
//
//		StringBuilder sb = new StringBuilder();
//		Collection<ITestNGMethod> failedMethodCollection = aResultMap.getAllMethods();
//		for (ITestNGMethod failedMethod : failedMethodCollection) {
//			sb.append("Method [" + failedMethod.getMethodName() + "] failed for these invocation numbers: [");
//			List<Integer> failedInvocationNumberList = failedMethod.getFailedInvocationNumbers();
//			for (int i = 0; i < failedInvocationNumberList.size(); i++) {
//				if (i != 0) {
//					sb.append(", ");
//				}
//				sb.append(failedInvocationNumberList.get(i));
//			}
//			sb.append("]");
//		}
//		if (sb.length() > 0) {
//			logger.error(sb.toString());
//		}
//	}
}
