package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiPlanningParameterTOResolver}
 * </p>
 * <p>
 * Description: Planning parameter TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.09.2021 13:47
 */
public interface BCiPlanningParameterTOResolver {

	/**
	 * Resolves affected car count
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return car count
	 */
	Long resolveAffectedCarCount(BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType, BCcDataId aPlanningParameterId);

	/**
	 * Resolves affected cars
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return cars
	 */
	List<BCcDataId> resolveAffectedCarIdList(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId);

	/**
	 * Updates dependent planning parameter data affected by last change
	 *
	 * @param aSessionUser session user
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @param aProcessTask process task
	 * @param aPlanningParameterResolver planning parameter resolver
	 */
	void updateChangedPlanningParameterDependentData(
			BCiSessionUser aSessionUser,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId,
			BCcProcessTask<BCcDataId> aProcessTask, BCiPlanningParameterResolver aPlanningParameterResolver);

	/**
	 * Creates planning parameter condition
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return planning parameter id
	 */
	BCiPlanningParameterCondition createPlanningParameterCondition(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId);

}
