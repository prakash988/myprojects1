package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcAdminCustomerContractConditionTestParameter}
 * </p>
 * <p>
 * Description: Admin customer contract condition test parameter implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2019 5:27 PM
 */
public class BCcAdminCustomerContractConditionTestParameter implements BCiAdminCustomerContractConditionTestParameter {

	private final BCcDataId customerContractConditionId;
	private final Integer expectedCustomerContractConditionCount;
	private final int expectedPeriodsToSplitCount;
	private final boolean testImportConditions;
	private final String importConditionFileName;
	private final BCiAdminCustomerContractConditionExpectedExceptions adminCustomerContractExpectedExceptions;

	/**
	 * Constructs {@link BCcAdminCustomerInterestTestParameter}
	 *
	 * @param aCustomerContractConditionId customer contract condition id
	 * @param aExpectedCustomerContractConditionCount expected customer contract condition count
	 * @param aExpectedPeriodsToSplitCount expected count of periods that have to be split
	 * @param aTestImportConditions test import conditions?
	 * @param aImportConditionFileName import condition file name
	 * @param aAdminCustomerContractExpectedExceptions admin customer contract expected exceptions
	 */
	public BCcAdminCustomerContractConditionTestParameter(
			BCcDataId aCustomerContractConditionId,
			Integer aExpectedCustomerContractConditionCount,
			int aExpectedPeriodsToSplitCount,
			boolean aTestImportConditions,
			String aImportConditionFileName,
			BCiAdminCustomerContractConditionExpectedExceptions aAdminCustomerContractExpectedExceptions) {
		super();
		customerContractConditionId = aCustomerContractConditionId;
		expectedCustomerContractConditionCount = aExpectedCustomerContractConditionCount;
		expectedPeriodsToSplitCount = aExpectedPeriodsToSplitCount;
		testImportConditions = aTestImportConditions;
		importConditionFileName = aImportConditionFileName;
		adminCustomerContractExpectedExceptions = aAdminCustomerContractExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerContractConditionId() {
		return customerContractConditionId;
	}

	@Override
	public Integer getExpectedCustomerContractConditionCount() {
		return expectedCustomerContractConditionCount;
	}

	@Override
	public Integer getExpectedPeriodsToSplitCount() {
		return expectedPeriodsToSplitCount;
	}

	@Override
	public boolean testImportConditions() {
		return testImportConditions;
	}

	@Override
	public String getImportConditionFileName() {
		return importConditionFileName;
	}

	@Override
	public BCiAdminCustomerContractConditionExpectedExceptions getExpectedExceptions() {
		return adminCustomerContractExpectedExceptions;
	}
}
