package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;

/**
 * <p>
 * Title: {@link BCcAdminCustomerInterestTestParameter}
 * </p>
 * <p>
 * Description: Admin customer interest test parameter implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Aug 25, 2014 1:08:40 PM
 * @version $Rev$
 */
public class BCcAdminCustomerInterestTestParameter implements BCiAdminCustomerInterestTestParameter {

	private final Integer expectedCustomerInterestCount;
	private final BCcDataId customerInterestId;
	private final BCcDataId customerInterestIdForModification;
	private final BCcDataId customerInterestGroupId;
	private final BCnCustomerInterestType customerInterestType;
	private final Integer expectedCustomerInterestGroupCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcAdminCustomerInterestTestParameter}
	 * 
	 * @param aExpectedCustomerInterestCount ...
	 * @param aCustomerInterestId ...
	 * @param aCustomerInterestIdForModification ...
	 * @param aCustomerInterestGroupId ...
	 * @param aCustomerInterestType ...
	 * @param aExpectedCustomerInterestGroupCount ...
	 * @param aExpectedExceptions ...
	 */
	public BCcAdminCustomerInterestTestParameter(
			Integer aExpectedCustomerInterestCount,
			BCcDataId aCustomerInterestId,
			BCcDataId aCustomerInterestIdForModification,
			BCcDataId aCustomerInterestGroupId,
			BCnCustomerInterestType aCustomerInterestType,
			Integer aExpectedCustomerInterestGroupCount,
			BCiExpectedExceptions aExpectedExceptions) {
		super();
		expectedCustomerInterestCount = aExpectedCustomerInterestCount;
		customerInterestId = aCustomerInterestId;
		customerInterestIdForModification = aCustomerInterestIdForModification;
		customerInterestGroupId = aCustomerInterestGroupId;
		customerInterestType = aCustomerInterestType;
		expectedCustomerInterestGroupCount = aExpectedCustomerInterestGroupCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public Integer getExpectedCustomerInterestCount() {
		return expectedCustomerInterestCount;
	}

	@Override
	public BCcDataId getCustomerInterestId() {
		return customerInterestId;
	}

	@Override
	public BCcDataId getCustomerInterestIdForModification() {
		return customerInterestIdForModification;
	}

	@Override
	public BCnCustomerInterestType getCustomerInterestType() {
		return customerInterestType;
	}

	@Override
	public Integer getExpectedCustomerInterestGroupCount() {
		return expectedCustomerInterestGroupCount;
	}

	@Override
	public BCcDataId getCustomerInterestGroupId() {
		return customerInterestGroupId;
	}

}
