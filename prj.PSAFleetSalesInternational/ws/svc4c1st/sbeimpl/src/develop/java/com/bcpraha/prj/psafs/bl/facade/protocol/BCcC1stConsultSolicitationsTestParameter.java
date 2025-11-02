package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcC1stConsultSolicitationsTestParameter}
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
public class BCcC1stConsultSolicitationsTestParameter extends BCcCommonTestParameter implements BCiC1stConsultSolicitationsTestParameter {

	private final String frrBrsNumber;
	private final String customerNationalIdent;
	private final String externalC1stCustomerIdent;
	private final String countryIso2Code;
	private final BCnStellantisBrand stellantisBrand;
	private final BCnProtocolRequestState protocolRequestState;
	private final int expectedProtocolRequestSolicitationCount;

	private final Class<?> expectedException;

	/**
	 * Instantiates protocol solicitation query test parameter.
	 *  @param aUserTestParameter the user test parameter
	 * @param aFrrBrsNumber the frr brs number
	 * @param aCustomerNationalIdent the customer national ident
	 * @param aExternalC1stCustomerIdent external c1st customer ident
	 * @param aCountryIso2Code the country iso 2 code
	 * @param aStellantisBrand the stellantis brand
	 * @param aProtocolRequestState the protocol request state
	 * @param aExpectedProtocolRequestSolicitationCount expected solicitation count
	 * @param aExpectedException the expected exception
	 */
	public BCcC1stConsultSolicitationsTestParameter(
			BCiUserTestParameter aUserTestParameter,
			String aFrrBrsNumber,
			String aCustomerNationalIdent,
			String aExternalC1stCustomerIdent,
			String aCountryIso2Code,
			BCnStellantisBrand aStellantisBrand,
			BCnProtocolRequestState aProtocolRequestState,
			int aExpectedProtocolRequestSolicitationCount, Class<?> aExpectedException) {
		super(aUserTestParameter);
		frrBrsNumber = aFrrBrsNumber;
		customerNationalIdent = aCustomerNationalIdent;
		externalC1stCustomerIdent = aExternalC1stCustomerIdent;
		countryIso2Code = aCountryIso2Code;
		stellantisBrand = aStellantisBrand;
		protocolRequestState = aProtocolRequestState;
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

	@Override
	public String getExternalC1stCustomerIdent() {
		return externalC1stCustomerIdent;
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
	public BCnStellantisBrand getStellantisBrand() {
		return stellantisBrand;
	}

	/**
	 * @return the solicitationState
	 */
	@Override
	public BCnProtocolRequestState getProtocolRequestState() {
		return protocolRequestState;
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
