package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;
import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionErrorCode;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationSubmissionTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation submission test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.12.2020 12:37
 */
public class BCcProtocolSolicitationSubmissionTestParameter extends BCcCommonTestParameter
		implements BCiProtocolSolicitationSubmissionTestParameter {

	private final String frrBrsNumber;
	private final String customerNationalIdent;
	private final String countryIso2Code;
	private final BCnPsaBrand psaBrand;
	private final String promoCode;
	private final List<String> carModelCodeList;
	private final Set<BCnSolicitationSubmissionErrorCode> errorCodeSet;
	private final Class<?> expectedException;

	/**
	 * Instantiates a new  protocol solicitation submission test parameter.
	 *
	 * @param aUserTestParameter the a user test parameter
	 * @param aFrrBrsNumber the a frr brs number
	 * @param aCustomerNationalIdent the a customer national ident
	 * @param aCountryIso2Code the a country iso 2 code
	 * @param aPsaBrand the a psa brand
	 * @param aPromoCode the a promo code
	 * @param aCarModelCodeList the a car model code list
	 * @param aErrorCodeSet the a error code set
	 * @param aExpectedException the a expected exception
	 */
	public BCcProtocolSolicitationSubmissionTestParameter(
			BCiUserTestParameter aUserTestParameter,
			String aFrrBrsNumber,
			String aCustomerNationalIdent,
			String aCountryIso2Code,
			BCnPsaBrand aPsaBrand,
			String aPromoCode,
			List<String> aCarModelCodeList,
			Set<BCnSolicitationSubmissionErrorCode> aErrorCodeSet,
			Class<?> aExpectedException) {
		super(aUserTestParameter);
		frrBrsNumber = aFrrBrsNumber;
		customerNationalIdent = aCustomerNationalIdent;
		countryIso2Code = aCountryIso2Code;
		psaBrand = aPsaBrand;
		promoCode = aPromoCode;
		carModelCodeList = aCarModelCodeList;
		errorCodeSet = aErrorCodeSet;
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
	 * @return the promoCode
	 */
	@Override
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * @return the carModelCodeList
	 */
	@Override
	public List<String> getCarModelCodeList() {
		return carModelCodeList;
	}

	/**
	 * @return the errorCodeSet
	 */
	@Override
	public Set<BCnSolicitationSubmissionErrorCode> getErrorCodeSet() {
		return errorCodeSet;
	}

	/**
	 * @return the expectedException
	 */
	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
