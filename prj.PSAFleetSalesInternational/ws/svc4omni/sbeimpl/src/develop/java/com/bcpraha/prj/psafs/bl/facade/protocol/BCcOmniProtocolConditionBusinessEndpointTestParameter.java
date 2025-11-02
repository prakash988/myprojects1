package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcOmniProtocolConditionBusinessEndpointTestParameter}
 * </p>
 * <p>
 * Description: Omni Protocol Condition Business Endpoint Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.01.2023 9:20
 */
public class BCcOmniProtocolConditionBusinessEndpointTestParameter extends BCcCommonTestParameter implements BCiOmniProtocolConditionBusinessEndpointTestParameter {

	private final String countryIso2Code;
	private final BCnStellantisBrand stellantisBrand;
	private final String externalC1stCustomerIdent;
	private final String customerNationalIdent;
	private final String externalDealerCode;
	private final boolean onlyCarLinesRequired;
	private final Set<String> errorSet;
	private final Class<?> expectedException;

	/**
	 * Constructs {@link BCcOmniProtocolConditionBusinessEndpointTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCountryIso2Code country iso 2 code
	 * @param aStellantisBrand stellantis brand
	 * @param aExternalC1stCustomerIdent external c1st customer ident
	 * @param aCustomerNationalIdent customer national ident
	 * @param aExternalDealerCode external dealer code
	 * @param aOnlyCarLinesRequired only car lines required
	 * @param aErrorSet error set
	 * @param aExpectedException expected exception
	 */
	public BCcOmniProtocolConditionBusinessEndpointTestParameter(
			BCiUserTestParameter aUserTestParameter,
			String aCountryIso2Code,
			BCnStellantisBrand aStellantisBrand,
			String aExternalC1stCustomerIdent,
			String aCustomerNationalIdent,
			String aExternalDealerCode,
			boolean aOnlyCarLinesRequired,
			Set<String> aErrorSet,
			Class<?> aExpectedException) {

		super(aUserTestParameter);
		countryIso2Code = aCountryIso2Code;
		stellantisBrand = aStellantisBrand;
		externalC1stCustomerIdent = aExternalC1stCustomerIdent;
		customerNationalIdent = aCustomerNationalIdent;
		externalDealerCode = aExternalDealerCode;
		onlyCarLinesRequired = aOnlyCarLinesRequired;
		errorSet = aErrorSet;
		expectedException = aExpectedException;
	}

	@Override
	public String getCountryIso2Code() {
		return countryIso2Code;
	}

	@Override
	public BCnStellantisBrand getStellantisBrand() {
		return stellantisBrand;
	}

	@Override
	public String getExternalC1stCustomerIdent() {
		return externalC1stCustomerIdent;
	}

	@Override
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	@Override
	public String getExternalDealerCode() {
		return externalDealerCode;
	}

	@Override
	public boolean isOnlyCarLinesRequired() {
		return onlyCarLinesRequired;
	}

	@Override
	public Set<String> getErrorSet() {
		return errorSet;
	}

	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
