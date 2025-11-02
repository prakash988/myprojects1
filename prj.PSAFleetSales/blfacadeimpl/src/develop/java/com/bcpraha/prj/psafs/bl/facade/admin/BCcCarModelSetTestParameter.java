package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarModelSetTestParameter}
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
 * @date 1.6.2018 13:29
 */
public class BCcCarModelSetTestParameter implements BCiCarModelSetTestParameter {

	private final Integer expectedCarModelSetCount;
	private final BCcDataId carModelSetId;
	private final String expectedCarModelSetCodeForCreation;
	private final String expectedCarModelSetCodeForModification;
	private final boolean expectedCarModelSetIsValid;
	private final List<BCcDataId> expectedInvalidCarModelIdList;
	private final List<BCcDataId> expectedCarModelIdList;
	private final BCiCarModelSetConditionTemplateTestParameter carModelSetConditionTemplateTestParameter;

	private final BCiCarModelSetExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelSetTestParameter}
	 *
	 * @param aExpectedCarModelSetCount expected car model set count
	 * @param aCarModelSetId car model set id
	 * @param aExpectedCarModelSetCodeForCreation expected car model set code for creation
	 * @param aExpectedCarModelSetCodeForModification expected car model set code for modification
	 * @param aExpectedCarModelIdList car model id List
	 * @param aExpectedInvalidCarModelIdList overlap car model id List
	 * @param aExpectedCarModelSetIsValid car model set is valid
	 * @param aCarModelSetConditionTemplateTestParameter test parameter
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelSetTestParameter(
			Integer aExpectedCarModelSetCount,
			BCcDataId aCarModelSetId,
			String aExpectedCarModelSetCodeForCreation,
			String aExpectedCarModelSetCodeForModification,
			List<BCcDataId> aExpectedCarModelIdList,
			List<BCcDataId> aExpectedInvalidCarModelIdList,
			boolean aExpectedCarModelSetIsValid,
			BCiCarModelSetConditionTemplateTestParameter aCarModelSetConditionTemplateTestParameter,
			BCiCarModelSetExpectedExceptions aExpectedExceptions) {
		super();
		expectedCarModelSetCount = aExpectedCarModelSetCount;
		carModelSetId = aCarModelSetId;
		expectedCarModelSetCodeForCreation = aExpectedCarModelSetCodeForCreation;
		expectedCarModelSetCodeForModification = aExpectedCarModelSetCodeForModification;
		expectedCarModelIdList = aExpectedCarModelIdList;
		expectedInvalidCarModelIdList = aExpectedInvalidCarModelIdList;
		expectedCarModelSetIsValid = aExpectedCarModelSetIsValid;
		carModelSetConditionTemplateTestParameter = aCarModelSetConditionTemplateTestParameter;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarModelSetExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public Integer getExpectedCarModelSetCount() {
		return expectedCarModelSetCount;
	}

	@Override
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	@Override
	public String getExpectedCarModelSetCodeForCreation() {
		return expectedCarModelSetCodeForCreation;
	}

	@Override
	public String getExpectedCarModelSetCodeForModification() {
		return expectedCarModelSetCodeForModification;
	}

	@Override
	public List<BCcDataId> getCarModelIdList() {
		return expectedCarModelIdList;
	}

	@Override
	public boolean getExpectedCarModelSetIsValid() {
		return expectedCarModelSetIsValid;
	}

	@Override
	public List<BCcDataId> getExpectedInvalidCarModelIdList() {
		return expectedInvalidCarModelIdList;
	}

	@Override
	public BCiCarModelSetConditionTemplateTestParameter getCarModelSetConditionTemplateTestParameter() {
		return carModelSetConditionTemplateTestParameter;
	}
}
