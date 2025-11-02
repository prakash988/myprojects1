package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarModelTestParameter}
 * </p>
 * <p>
 * Description: Car model test parameter implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 31:58
 */
public class BCcCarModelTestParameter implements BCiCarModelTestParameter {

	private final BCiValidateCarModelSetTestParameter validateCarModelSetTestParameter;
	private final Integer expectedCarModelCount;
	private final BCcDataId carModelId;
	private final BCcDataId carLineId;
	private final List<BCiCarModelAttributeTestParameter> carModelAttributeTestParameterList;
	private final String expectedCarModelCodeForCreation;
	private final String expectedCarModelCodeForModification;

	private final BCiCarModelExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelTestParameter}
	 *
	 * @param aValidateCarModelSetTestParameter validate car model set test parameter
	 * @param aExpectedCarModelCount expected car model count
	 * @param aCarModelId car model id
	 * @param aCarLineId car line id
	 * @param aCarModelAttributeTestParameterList test parameter
	 * @param aExpectedCarModelCodeForCreation car model code for creation
	 * @param aExpectedCarModelCodeForModification car model code for modification
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelTestParameter(
			BCiValidateCarModelSetTestParameter aValidateCarModelSetTestParameter,
			Integer aExpectedCarModelCount,
			BCcDataId aCarModelId,
			BCcDataId aCarLineId, List<BCiCarModelAttributeTestParameter> aCarModelAttributeTestParameterList,
			String aExpectedCarModelCodeForCreation,
			String aExpectedCarModelCodeForModification,
			BCiCarModelExpectedExceptions aExpectedExceptions) {
		super();
		validateCarModelSetTestParameter = aValidateCarModelSetTestParameter;
		expectedCarModelCount = aExpectedCarModelCount;
		carModelId = aCarModelId;
		carLineId = aCarLineId;
		carModelAttributeTestParameterList = aCarModelAttributeTestParameterList;
		expectedCarModelCodeForCreation = aExpectedCarModelCodeForCreation;
		expectedCarModelCodeForModification = aExpectedCarModelCodeForModification;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarModelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCiValidateCarModelSetTestParameter getValidateCarModelSetTestParameter() {
		return validateCarModelSetTestParameter;
	}

	@Override
	public Integer getExpectedCarModelCount() {
		return expectedCarModelCount;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCcDataId getCarLineId() {
		return carLineId;
	}

	@Override
	public List<BCiCarModelAttributeTestParameter> getCarModelAttributeTestParameterList() {
		return carModelAttributeTestParameterList;
	}

	@Override
	public String getExpectedCarModelCodeForCreation() {
		return expectedCarModelCodeForCreation;
	}

	@Override
	public String getExpectedCarModelCodeForModification() {
		return expectedCarModelCodeForModification;
	}

}
