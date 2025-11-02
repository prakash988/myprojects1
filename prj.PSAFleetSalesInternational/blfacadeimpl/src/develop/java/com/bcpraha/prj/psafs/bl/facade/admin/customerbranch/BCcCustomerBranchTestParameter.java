package com.bcpraha.prj.psafs.bl.facade.admin.customerbranch;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerBranchTestParameter}
 * </p>
 * <p>
 * Description: Customer branch test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/04/2021 12:57
 */
public class BCcCustomerBranchTestParameter extends BCcCommonTestParameter implements BCiCustomerBranchTestParameter {
	private final BCcDataId customerBranchId;
	private final String newCustomerBranchName;
	private final String newCustomerBranchCode;
	private final String newCustomerBranchExternalCode;
	private final boolean newActive;
	private final String customerBranchName;
	private final String customerBranchCode;
	private final String customerBranchExternalCode;
	private final boolean active;
	private final BCcDataId marketId;
	private final Integer expectedCustomerBranchCount;
	private final BCiCustomerBranchExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerBranchTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCustomerBranchId Customer branch id
	 * @param aNewCustomerBranchName Customer branch name
	 * @param aNewCustomerBranchCode Customer branch code
	 * @param aNewCustomerBranchExternalCode Customer branch external code
	 * @param aNewActive Customer branch active
	 * @param aCustomerBranchName Customer branch name
	 * @param aCustomerBranchCode Customer branch code
	 * @param aCustomerBranchExternalCode Customer branch external code
	 * @param aActive Customer branch active
	 * @param aMarketId market id
	 * @param aExpectedCustomerBranchCount expected Customer branch count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerBranchTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCustomerBranchId,
			String aNewCustomerBranchName,
			String aNewCustomerBranchCode,
			String aNewCustomerBranchExternalCode,
			boolean aNewActive,
			String aCustomerBranchName,
			String aCustomerBranchCode,
			String aCustomerBranchExternalCode,
			boolean aActive,
			BCcDataId aMarketId,
			int aExpectedCustomerBranchCount,
			BCiCustomerBranchExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		customerBranchId = aCustomerBranchId;
		newCustomerBranchName = aNewCustomerBranchName;
		newCustomerBranchCode = aNewCustomerBranchCode;
		newCustomerBranchExternalCode = aNewCustomerBranchExternalCode;
		newActive = aNewActive;
		customerBranchName = aCustomerBranchName;
		customerBranchCode = aCustomerBranchCode;
		customerBranchExternalCode = aCustomerBranchExternalCode;
		active = aActive;
		marketId = aMarketId;
		expectedCustomerBranchCount = aExpectedCustomerBranchCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerBranchId() {
		return customerBranchId;
	}

	@Override
	public String getNewCustomerBranchName() {
		return newCustomerBranchName;
	}

	@Override
	public String getNewCustomerBranchCode() {
		return newCustomerBranchCode;
	}

	@Override
	public String getNewCustomerBranchExternalCode() {
		return newCustomerBranchExternalCode;
	}

	@Override
	public boolean getNewActive() {
		return newActive;
	}

	@Override
	public String getCustomerBranchName() {
		return customerBranchName;
	}

	@Override
	public String getCustomerBranchCode() {
		return customerBranchCode;
	}

	@Override
	public String getCustomerBranchExternalCode() {
		return customerBranchExternalCode;
	}

	@Override
	public boolean getActive() {
		return active;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public int getExpectedCustomerBranchCount() {
		return expectedCustomerBranchCount;
	}

	@Override
	public BCiCustomerBranchExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
