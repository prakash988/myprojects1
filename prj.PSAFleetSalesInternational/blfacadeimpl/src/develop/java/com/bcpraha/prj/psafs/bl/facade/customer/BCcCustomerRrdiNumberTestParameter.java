package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCustomerRrdiNumberTestParameter}
 * </p>
 * <p>
 * Description:  customer rrdi number test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/26/2020 4:26 PM
 */
public class BCcCustomerRrdiNumberTestParameter implements BCiCustomerRrdiNumberTestParameter {

	private final BCcDataId customerRrdiNumberId;
	private final BCcDataId customerId;
	private final BCcDataId mandantId;
	private final String rrdiNumber;
	private final String searchPattern;
	private final Integer expectedSearchResultCount;
	private final Integer expectedCustomerRrdiNumberRelationCount;
	private final BCiCustomerRrdiNumberExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerRrdiNumberTestParameter}
	 *
	 * @param aCustomerRrdiNumberId Identifier of the customer rrdi number eo
	 * @param aCustomerId Identifier of the customer eo
	 * @param aMandantId Identifier of the mandant eo
	 * @param aRrdiNumber rrdi number
	 * @param aSearchPattern search pattern for the rrdi
	 * @param aExpectedSearchResultCount expected rrdi number count
	 * @param aExpectedCustomerRrdiNumberRelationCount Expected number of customer rrdi number relations
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerRrdiNumberTestParameter(
			BCcDataId aCustomerRrdiNumberId,
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			String aRrdiNumber,
			String aSearchPattern,
			Integer aExpectedSearchResultCount,
			Integer aExpectedCustomerRrdiNumberRelationCount,
			BCiCustomerRrdiNumberExpectedExceptions aExpectedExceptions) {

		customerRrdiNumberId = aCustomerRrdiNumberId;
		customerId = aCustomerId;
		mandantId = aMandantId;
		rrdiNumber = aRrdiNumber;
		searchPattern = aSearchPattern;
		expectedSearchResultCount = aExpectedSearchResultCount;
		expectedCustomerRrdiNumberRelationCount = aExpectedCustomerRrdiNumberRelationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerRrdiNumberId() {
		return customerRrdiNumberId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public Integer getExpectedSearchResultCount() {
		return expectedSearchResultCount;
	}

	@Override
	public Integer getExpectedCustomerRrdiNumberRelationCount() {
		return expectedCustomerRrdiNumberRelationCount;
	}

	@Override
	public BCiCustomerRrdiNumberExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
