package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;
import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudySubmissionErrorCode;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudySubmissionTestParameter}
 * </p>
 * <p>
 * Description: Profitability study submission test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.07.2021 11:03
 */
public class BCcProfitabilityStudySubmissionTestParameter implements BCiProfitabilityStudySubmissionTestParameter {

	private final BCnPsaBrand brand;
	private final String customerCode;
	private final String protocolCode;
	private final String countryIso2Code;
	private final List<String> carModelCodeList;
	private final Set<BCnProfitabilityStudySubmissionErrorCode> errorCodeSet;
	private final Class<?> expectedException;

	/**
	 * @param aBrand brand
	 * @param aCustomerCode customer code
	 * @param aProtocolCode protocol code
	 * @param aCountryIso2Code country code
	 * @param aCarModelCodeList car model list
	 * @param aErrorCodeSet error code set
	 * @param aExpectedException e
	 */
	public BCcProfitabilityStudySubmissionTestParameter(
			BCnPsaBrand aBrand,
			String aCustomerCode,
			String aProtocolCode,
			String aCountryIso2Code,
			List<String> aCarModelCodeList,
			Set<BCnProfitabilityStudySubmissionErrorCode> aErrorCodeSet,
			Class<?> aExpectedException) {
		brand = aBrand;
		customerCode = aCustomerCode;
		protocolCode = aProtocolCode;
		countryIso2Code = aCountryIso2Code;
		carModelCodeList = aCarModelCodeList;
		errorCodeSet = aErrorCodeSet;
		expectedException = aExpectedException;
	}

	@Override
	public BCnPsaBrand getBrand() {
		return brand;
	}

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	@Override
	public String getCountryIso2Code() {
		return countryIso2Code;
	}

	public List<String> getCarModelCodeList() {
		return carModelCodeList;
	}

	@Override
	public Set<BCnProfitabilityStudySubmissionErrorCode> getErrorCodeSet() {
		return errorCodeSet;
	}

	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
