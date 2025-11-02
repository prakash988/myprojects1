package com.bcpraha.prj.psafs.bl.facade.admin.customerorigin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerOriginTestParameter}
 * </p>
 * <p>
 * Description: Customer Origin Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:25
 */
public class BCcCustomerOriginTestParameter extends BCcCommonTestParameter implements BCiCustomerOriginTestParameter {
	private final BCcDataId customerOriginId;
	private final String newCustomerOriginName;
	private final String newCustomerOriginCode;
	private final String newCustomerOriginExternalCode;
	private final boolean newActive;
	private final BCnCustomerCareType newCustomerCareType;
	private final BCcDataId newMarketId;
	private final String customerOriginName;
	private final String customerOriginCode;
	private final String customerOriginExternalCode;
	private final boolean active;
	private final BCnCustomerCareType customerCareType;
	private final Integer expectedCustomerOriginCount;
	private final BCiCustomerOriginExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerOriginTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCustomerOriginId Customer origin id
	 * @param aNewCustomerOriginName Customer origin name
	 * @param aNewCustomerOriginCode Customer origin code
	 * @param aNewCustomerOriginExternalCode Customer origin external code
	 * @param aNewActive Customer origin active
	 * @param aNewCustomerCareType Customer care type
	 * @param aNewMarketId market id
	 * @param aCustomerOriginName Customer origin name
	 * @param aCustomerOriginCode Customer origin code
	 * @param aCustomerOriginExternalCode Customer origin external code
	 * @param aActive Customer origin active
	 * @param aCustomerCareType Customer care type
	 * @param aExpectedCustomerOriginCount expected Customer origin count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerOriginTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCustomerOriginId,
			String aNewCustomerOriginName,
			String aNewCustomerOriginCode,
			String aNewCustomerOriginExternalCode,
			boolean aNewActive,
			BCnCustomerCareType aNewCustomerCareType,
			BCcDataId aNewMarketId,
			String aCustomerOriginName,
			String aCustomerOriginCode,
			String aCustomerOriginExternalCode,
			boolean aActive,
			BCnCustomerCareType aCustomerCareType,
			int aExpectedCustomerOriginCount,
			BCiCustomerOriginExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		customerOriginId = aCustomerOriginId;
		newCustomerOriginName = aNewCustomerOriginName;
		newCustomerOriginCode = aNewCustomerOriginCode;
		newCustomerOriginExternalCode = aNewCustomerOriginExternalCode;
		newActive = aNewActive;
		newCustomerCareType = aNewCustomerCareType;
		newMarketId = aNewMarketId;
		customerOriginName = aCustomerOriginName;
		customerOriginCode = aCustomerOriginCode;
		customerOriginExternalCode = aCustomerOriginExternalCode;
		active = aActive;
		customerCareType = aCustomerCareType;
		expectedCustomerOriginCount = aExpectedCustomerOriginCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerOriginId() {
		return customerOriginId;
	}

	@Override
	public String getNewCustomerOriginName() {
		return newCustomerOriginName;
	}

	@Override
	public String getNewCustomerOriginCode() {
		return newCustomerOriginCode;
	}

	@Override
	public String getNewCustomerOriginExternalCode() {
		return newCustomerOriginExternalCode;
	}

	@Override
	public boolean getNewActive() {
		return newActive;
	}

	@Override
	public BCnCustomerCareType getNewCustomerCareType() {
		return newCustomerCareType;
	}

	@Override
	public BCcDataId getNewMarketId() {
		return newMarketId;
	}

	@Override
	public String getCustomerOriginName() {
		return customerOriginName;
	}

	@Override
	public String getCustomerOriginCode() {
		return customerOriginCode;
	}

	@Override
	public String getCustomerOriginExternalCode() {
		return customerOriginExternalCode;
	}

	@Override
	public boolean getActive() {
		return active;
	}

	@Override
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	@Override
	public int getExpectedCustomerOriginCount() {
		return expectedCustomerOriginCount;
	}

	@Override
	public BCiCustomerOriginExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
