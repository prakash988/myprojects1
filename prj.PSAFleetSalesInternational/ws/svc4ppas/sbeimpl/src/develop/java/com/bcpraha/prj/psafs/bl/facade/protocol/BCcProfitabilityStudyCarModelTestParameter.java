package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyCarModelTestParameter}
 * </p>
 * <p>
 * Description: Car Model Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.02.2022 17:44
 */
public class BCcProfitabilityStudyCarModelTestParameter implements BCiProfitabilityStudyCarModelTestParameter {

	private final String carModelCode;
	private final Collection<String> carModelOptionCodeCollection;
	private final Collection<BCiProfitabilityStudyCarModelVersionTestParameter> profitabilityStudyCarModelVersionTestParameterCollection;

	/**
	 * @param aCarModelCode car model code
	 * @param aCarModelOptionCodeCollection car model option code collection
	 * @param aProfitabilityStudyCarModelVersionTestParameterCollection car model version test parameter collection
	 */
	public BCcProfitabilityStudyCarModelTestParameter(
			String aCarModelCode,
			Collection<String> aCarModelOptionCodeCollection,
			Collection<BCiProfitabilityStudyCarModelVersionTestParameter> aProfitabilityStudyCarModelVersionTestParameterCollection) {
		carModelCode = aCarModelCode;
		carModelOptionCodeCollection = aCarModelOptionCodeCollection;
		profitabilityStudyCarModelVersionTestParameterCollection = aProfitabilityStudyCarModelVersionTestParameterCollection;
	}

	@Override
	public String getCarModelCode() {
		return carModelCode;
	}

	@Override
	public Collection<String> getCarModelOptionCodeCollection() {
		return carModelOptionCodeCollection;
	}

	@Override
	public Collection<BCiProfitabilityStudyCarModelVersionTestParameter> getProfitabilityStudyCarModelVersionTestParameterCollection() {
		return profitabilityStudyCarModelVersionTestParameterCollection;
	}
}
