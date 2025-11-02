package com.bcpraha.prj.sdbp.bl.facade.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCarTestParameter}
 * </p>
 * <p>
 * Description: Car test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:49
 */
public class BCcCarTestParameter extends BCcCommonTestParameter implements BCiCarTestParameter {

	private final BCcDataId carId;
	private final String carSelectionDocumentPath;
	private final BCnCarSelectionDocumentType carSelectionDocumentType;
	private final Integer expectedCarCount;
	private final BCiCarExpectedExceptions expectedExceptions;
	private final BCcDataId planningParameterId;
	private final BCnPlanningParameterDefinitionType planningParameterDefinitionType;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aCarId car id
	 * @param aCarSelectionDocumentPath car selection document path
	 * @param aCarSelectionDocumentType car selection document type
	 * @param aExpectedCarCount expected car count
	 * @param aExpectedExceptions expected exceptions
	 * @param aPlanningParameterId planning parameter id
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 */
	public BCcCarTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCarId,
			String aCarSelectionDocumentPath,
			BCnCarSelectionDocumentType aCarSelectionDocumentType,
			Integer aExpectedCarCount,
			BCiCarExpectedExceptions aExpectedExceptions,
			BCcDataId aPlanningParameterId,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType) {
		super(aUserTestParameter);
		carId = aCarId;
		carSelectionDocumentPath = aCarSelectionDocumentPath;
		carSelectionDocumentType = aCarSelectionDocumentType;
		expectedCarCount = aExpectedCarCount;
		expectedExceptions = aExpectedExceptions;
		planningParameterId = aPlanningParameterId;
		planningParameterDefinitionType = aPlanningParameterDefinitionType;
	}

	public BCcDataId getCarId() {
		return carId;
	}

	@Override
	public String getCarSelectionDocumentPath() {
		return carSelectionDocumentPath;
	}

	@Override
	public BCnCarSelectionDocumentType getCarSelectionDocumentType() {
		return carSelectionDocumentType;
	}

	public Integer getExpectedCarCount() {
		return expectedCarCount;
	}

	@Override
	public BCiCarExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getPlanningParameterId() {
		return planningParameterId;
	}

	@Override
	public BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType() {
		return planningParameterDefinitionType;
	}
}
