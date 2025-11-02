package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanningParameterOperationResultOTO}
 * </p>
 * <p>
 * Description: Planning parameter operation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2021 16:09
 */
@PlTO
public interface BCiPlanningParameterOperationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return planning parameter id
	 */
	BCcDataId getPlanningParameterId();

	/**
	 * @return is dependent data recalculation necessary
	 */
	boolean isDependentDataRecalculationNecessary();

	/**
	 * @return duplicated parameter list
	 */
	List<String> getDuplicatedPlanningParameterList();

}
