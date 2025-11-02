package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudySubmissionTestParameter}
 * </p>
 * <p>
 * Description: Profitability Study Submission Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.02.2022 18:15
 */
public class BCcProfitabilityStudySubmissionTestParameter implements BCiProfitabilityStudySubmissionTestParameter {

	private final String userIdent;
	private final String marketCode;
	private final BCnStellantisBrand brand;
	private final String studyCode;
	private final String protocolCode;
	private final Collection<BCiProfitabilityStudyCarModelTestParameter> carModelTestParameterCollection;
	private final Set<BCnPpasStudySubmissionErrorType> errorCodeSet;
	private final List<String> lcdv16CodeList;
	private final List<String> lcdv16ErrorList;

	private final Class<?> expectedException;

	/**
	 * @param aUserIdent system code
	 * @param aMarketCode market code
	 * @param aBrand the brand
	 * @param aStudyCode study code
	 * @param aProtocolCode protocol code
	 * @param aCarModelTestParameterCollection car model test parameter collection
	 * @param aErrorCodeSet error code set
	 * @param aLcdv16CodeList lcdv code list
	 * @param aLcdv16ErrorList lcdv error list
	 * @param aExpectedException e
	 */
	public BCcProfitabilityStudySubmissionTestParameter(
			String aUserIdent,
			String aMarketCode,
			BCnStellantisBrand aBrand,
			String aStudyCode,
			String aProtocolCode,
			Collection<BCiProfitabilityStudyCarModelTestParameter> aCarModelTestParameterCollection,
			Set<BCnPpasStudySubmissionErrorType> aErrorCodeSet,
			List<String> aLcdv16CodeList,
			List<String> aLcdv16ErrorList,
			Class<?> aExpectedException) {
		userIdent = aUserIdent;
		marketCode = aMarketCode;
		brand = aBrand;
		studyCode = aStudyCode;
		protocolCode = aProtocolCode;
		carModelTestParameterCollection = aCarModelTestParameterCollection;
		errorCodeSet = aErrorCodeSet;
		lcdv16CodeList = aLcdv16CodeList;
		lcdv16ErrorList = aLcdv16ErrorList;
		expectedException = aExpectedException;
	}

	@Override
	public String getUserIdent() {
		return userIdent;
	}

	@Override
	public String getMarketCode() {
		return marketCode;
	}

	@Override
	public BCnStellantisBrand getBrand() {
		return brand;
	}

	@Override
	public String getStudyCode() {
		return studyCode;
	}

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	@Override
	public Collection<BCiProfitabilityStudyCarModelTestParameter> getProfitabilityStudyCarModelTestParameterCollection() {
		return carModelTestParameterCollection;
	}

	@Override
	public Set<BCnPpasStudySubmissionErrorType> getErrorCodeSet() {
		return errorCodeSet;
	}

	@Override
	public List<String> getLcdv16CodeList() {
		return lcdv16CodeList;
	}

	@Override
	public List<String> getLcdv16ErrorList() {
		return lcdv16ErrorList;
	}

	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
