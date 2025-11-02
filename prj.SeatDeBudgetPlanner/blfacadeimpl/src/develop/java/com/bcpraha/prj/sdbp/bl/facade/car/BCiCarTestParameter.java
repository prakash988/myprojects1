package com.bcpraha.prj.sdbp.bl.facade.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;

/**
 * <p>
 * Title: {@link BCiCarTestParameter}
 * </p>
 * <p>
 * Description: Car Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:48
 */
public interface BCiCarTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCarExpectedExceptions> {

	/**
	 * @return car id
	 */
	BCcDataId getCarId();

	/**
	 * @return car vin document path
	 */
	String getCarSelectionDocumentPath();

	/**
	 * @return car selection document type
	 */
	BCnCarSelectionDocumentType getCarSelectionDocumentType();

	/**
	 * @return expected car count
	 */
	Integer getExpectedCarCount();

	/**
	 * @return planning parameter id
	 */
	BCcDataId getPlanningParameterId();

	/**
	 * @return planning parameter definition type
	 */
	BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType();

}
