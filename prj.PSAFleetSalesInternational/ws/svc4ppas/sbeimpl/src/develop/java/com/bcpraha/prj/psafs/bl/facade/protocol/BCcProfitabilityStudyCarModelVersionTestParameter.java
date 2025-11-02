package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: Car Model Version Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.02.2022 17:53
 */
public class BCcProfitabilityStudyCarModelVersionTestParameter implements BCiProfitabilityStudyCarModelVersionTestParameter {

	private final String carModelVersionCode;
	private final Collection<String> carModelOptionCodeCollection;

	/**
	 * @param aCarModelVersionCode LCDV code
	 * @param aCarModelOptionCodeCollection car model option code collection
	 */
	public BCcProfitabilityStudyCarModelVersionTestParameter(
			String aCarModelVersionCode,
			Collection<String> aCarModelOptionCodeCollection) {
		carModelVersionCode = aCarModelVersionCode;
		carModelOptionCodeCollection = aCarModelOptionCodeCollection;
	}

	@Override
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	@Override
	public Collection<String> getCarModelOptionCodeCollection() {
		return carModelOptionCodeCollection;
	}
}
