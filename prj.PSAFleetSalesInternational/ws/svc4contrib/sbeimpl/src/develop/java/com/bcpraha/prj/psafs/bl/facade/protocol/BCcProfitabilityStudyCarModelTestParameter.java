package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyCarModelTestParameter}
 * </p>
 * <p>
 * Description: profitability study car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/23/2021 15:41 PM
 */
public class BCcProfitabilityStudyCarModelTestParameter implements BCiProfitabilityStudyCarModelTestParameter {

	private final BCnPsaBrand brand;
	private final String iso2CountryCode;
	private final List<String> carModelVersionCodeList;
	private final Class<?> expectedException;

	/**
	 * @param aBrand brand
	 * @param aCountryIso2Code iso 2 country code
	 * @param aCarModelVersionCodeList lcdv code list
	 * @param aExpectedException expected exception
	 */
	public BCcProfitabilityStudyCarModelTestParameter(
			BCnPsaBrand aBrand,
			String aCountryIso2Code,
			List<String> aCarModelVersionCodeList,
			Class<?> aExpectedException) {
		brand = aBrand;
		iso2CountryCode = aCountryIso2Code;
		carModelVersionCodeList = aCarModelVersionCodeList;
		expectedException = aExpectedException;
	}

	@Override
	public BCnPsaBrand getBrand() {
		return brand;
	}

	@Override
	public String getCountryIso2Code() {
		return iso2CountryCode;
	}

	@Override
	public List<String> getCarModelVersionCodeList() {
		return carModelVersionCodeList;
	}

	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
