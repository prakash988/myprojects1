package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationState;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationQueryTestParameter}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.12.2020 14:57
 */
public class BCcProtocolSolicitationQueryTestParameter extends BCcCommonTestParameter implements BCiProtocolSolicitationQueryTestParameter {

	private final String frrBrsNumber;
	private final String customerNationalIdent;
	private final String countryIso2Code;
	private final BCnPsaBrand psaBrand;
	private final BCnSolicitationState solicitationState;
	private final boolean successExpected;
	private final int expectedProtocolRequestSolicitationCount;
	private final Class<?> expectedException;

	/**
	 * Instantiates protocol solicitation query test parameter.
	 *
	 * @param aUserTestParameter the user test parameter
	 * @param aFrrBrsNumber the frr brs number
	 * @param aCustomerNationalIdent the customer national ident
	 * @param aCountryIso2Code the country iso 2 code
	 * @param aPsaBrand the psa brand
	 * @param aSolicitationState the solicitation state
	 * @param aSuccessExpected success expected
	 * @param aExpectedProtocolRequestSolicitationCount expected solicitation count
	 * @param aExpectedException the expected exception
	 */
	public BCcProtocolSolicitationQueryTestParameter(
			BCiUserTestParameter aUserTestParameter,
			String aFrrBrsNumber,
			String aCustomerNationalIdent,
			String aCountryIso2Code,
			BCnPsaBrand aPsaBrand,
			BCnSolicitationState aSolicitationState,
			boolean aSuccessExpected,
			int aExpectedProtocolRequestSolicitationCount, Class<?> aExpectedException) {
		super(aUserTestParameter);
		frrBrsNumber = aFrrBrsNumber;
		customerNationalIdent = aCustomerNationalIdent;
		countryIso2Code = aCountryIso2Code;
		psaBrand = aPsaBrand;
		solicitationState = aSolicitationState;
		successExpected = aSuccessExpected;
		expectedProtocolRequestSolicitationCount = aExpectedProtocolRequestSolicitationCount;
		expectedException = aExpectedException;
	}

	/**
	 * @return the frrBrsNumber
	 */
	@Override
	public String getFrrBrsNumber() {
		return frrBrsNumber;
	}

	/**
	 * @return the customerNationalIdent
	 */
	@Override
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the countryIso2Code
	 */
	@Override
	public String getCountryIso2Code() {
		return countryIso2Code;
	}

	/**
	 * @return the psaBrand
	 */
	@Override
	public BCnPsaBrand getPsaBrand() {
		return psaBrand;
	}

	/**
	 * @return the solicitationState
	 */
	@Override
	public BCnSolicitationState getSolicitationState() {
		return solicitationState;
	}

	/**
	 * @return the successExpected
	 */
	@Override
	public boolean isSuccessExpected() {
		return successExpected;
	}

	/**
	 * @return the expectedProtocolRequestSolicitationCount
	 */
	@Override
	public int getExpectedProtocolRequestSolicitationCount() {
		return expectedProtocolRequestSolicitationCount;
	}

	/**
	 * @return the expectedException
	 */
	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
