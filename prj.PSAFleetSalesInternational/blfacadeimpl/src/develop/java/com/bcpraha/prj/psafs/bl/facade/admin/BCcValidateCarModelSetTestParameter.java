package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcValidateCarModelSetTestParameter}
 * </p>
 * <p>
 * Description: validate car model set test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/12/2019 10:09 AM
 */
public class BCcValidateCarModelSetTestParameter implements BCiValidateCarModelSetTestParameter {

	private final BCcDataId carLineId;
	private final List<List<BCiCarModelAttributeTestParameter>> carModelAttributeTestParameterList;
	private final boolean expectedCarModelSetValidation;

	/**
	 * @param aCarLineId car line id
	 * @param aCarModelAttributeTestParameterList car model attribute test parameter list
	 * @param aExpectedCarModelSetValidation expected models
	 */
	public BCcValidateCarModelSetTestParameter(
			BCcDataId aCarLineId,
			List<List<BCiCarModelAttributeTestParameter>> aCarModelAttributeTestParameterList,
			boolean aExpectedCarModelSetValidation) {
		carLineId = aCarLineId;
		carModelAttributeTestParameterList = aCarModelAttributeTestParameterList;
		expectedCarModelSetValidation = aExpectedCarModelSetValidation;
	}

	@Override
	public BCcDataId getCarLineId() {
		return carLineId;
	}

	@Override
	public List<List<BCiCarModelAttributeTestParameter>> getCarModelAttributeTestParameterList() {
		return carModelAttributeTestParameterList;
	}

	@Override
	public boolean getExpectedCarModelSetValidation() {
		return expectedCarModelSetValidation;
	}
}
