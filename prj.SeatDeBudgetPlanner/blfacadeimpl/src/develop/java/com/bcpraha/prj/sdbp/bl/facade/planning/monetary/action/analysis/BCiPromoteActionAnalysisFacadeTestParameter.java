package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis;

import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisFacadeTestParameter}
 * </p>
 * <p>
 * Description: Promote action analysis facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 31.3.2023
 */
public interface BCiPromoteActionAnalysisFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets promote action analysis type
	 *
	 * @return promote action analysis type
	 */
	BCnPromoteActionAnalysisType getPromoteActionAnalysisType();

	/**
	 * Gets valid since
	 *
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until
	 *
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * Gets promote action id
	 *
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * Gets car model id
	 *
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * Gets customer category id
	 *
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * Gets data source type
	 *
	 * @return data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * Gets the planning sheet A
	 *
	 * @return the planning sheet A
	 */
	BCcDataId getPlanningSheetAId();

	/**
	 * Gets the planning sheet B
	 *
	 * @return the planning sheet B
	 */
	BCcDataId getPlanningSheetBId();

	/**
	 * Gets the baseline budget map
	 *
	 * @return the baseline budget map
	 */
	Map<BCnCarBrand, BCcDataId> getBaselineBudgetMap();

	/**
	 * Gets expected promote action analysis item count
	 *
	 * @return expected promote action analysis item count
	 */
	Integer getExpectedPromoteActionAnalysisItemCount();

	/**
	 * Gets promote action analysis expected exceptions
	 *
	 * @return promote action analysis expected exceptions
	 */
	BCiPromoteActionAnalysisExpectedExceptions getPromoteActionAnalysisExpectedExceptions();

}
