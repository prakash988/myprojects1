package com.bcpraha.prj.psafs.bl.common;

import java.math.BigDecimal;

import org.springframework.test.context.testng.AbstractTransactionalTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.Listeners;

/**
 * <p>
 * Title: {@link BCcAbstractCommonTransactionalTest}
 * </p>
 * <p>
 * Description: Abstract common transactional test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 5.2.2013 21:43:28
 */
@Listeners(value = {
		BCcTestListener.class
})
public abstract class BCcAbstractCommonTransactionalTest extends AbstractTransactionalTestNGSpringContextTests {

//	/**
//	 * Sets up the time mock
//	 */
//	@BeforeSuite
//	public void setupSystemTime() {
//		BCsSystemTimeShifter.setIsoDate("2021-03-01T12:00:00Z");
//	}
//
//	/**
//	 * Resets the time mocks
//	 */
//	@AfterSuite
//	public void tearDownSystemTime() {
//		BCsSystemTimeShifter.reset();
//	}

	/**
	 * Assert equals method. The BigDecimal values are compared through {@link Comparable#compareTo(Object)} method
	 *
	 * @param <T> a type
	 * @param aActual The actual value
	 * @param aExpected The expected value
	 */
	protected <T> void enhancedAssertEquals(T aActual, T aExpected) {
		if (aActual instanceof BigDecimal && aExpected instanceof BigDecimal) {
			BigDecimal actualBigDecimalValue = (BigDecimal) aActual;
			BigDecimal expectedBigDecimalValue = (BigDecimal) aExpected;

			Assert.assertEquals(actualBigDecimalValue.compareTo(expectedBigDecimalValue), 0);
		}
		else {
			Assert.assertEquals(aActual, aExpected);
		}
	}

}
