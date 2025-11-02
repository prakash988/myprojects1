package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceTestParameter}
 * </p>
 * <p>
 * Description: The customer performance test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14. 11. 2016 16:18:28
 * @version $Rev$
 */
public class BCcCustomerPerformanceTestParameter extends BCcCommonTestParameter implements BCiCustomerPerformanceTestParameter {

	private final BCcDataId customerId;
	private final Integer selectedYear;
	private final Integer expectedCustomerPerformanceCount;
	private final BCiCustomerPerformanceExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerPerformanceTestParameter}
	 * 
	 * @param aUserTestParameter user test parameter
	 * @param aCustomerId customer id
	 * @param aSelectedYear selected year
	 * @param aExpectedCustomerPerformanceCount expected customer performance count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerPerformanceTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCustomerId,
			Integer aSelectedYear,
			Integer aExpectedCustomerPerformanceCount,
			BCiCustomerPerformanceExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		customerId = aCustomerId;
		selectedYear = aSelectedYear;
		expectedCustomerPerformanceCount = aExpectedCustomerPerformanceCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCustomerPerformanceExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public Integer getSelectedYear() {
		return selectedYear;
	}

	@Override
	public Integer getExpectedCustomerPerformanceCount() {
		return expectedCustomerPerformanceCount;
	}

}
